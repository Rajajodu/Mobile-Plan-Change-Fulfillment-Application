package com.telecom.mobileplan.ai.service;

import com.telecom.mobileplan.ai.dto.*;
import com.telecom.mobileplan.plan.entity.Plan;
import com.telecom.mobileplan.plan.repository.PlanRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class GroqAiServiceImpl implements AiService {

    @Value("${groq.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate;
    private final PlanRepository planRepository;

    public GroqAiServiceImpl(
            RestTemplate restTemplate,
            PlanRepository planRepository) {

        this.restTemplate = restTemplate;
        this.planRepository = planRepository;
    }

    // =====================================================
    // INTENT DETECTION
    // =====================================================
    private boolean isPlanRelated(String question) {

        if (question == null) return false;

        String q = question.toLowerCase();

        return q.contains("plan")
            || q.contains("price")
            || q.contains("cost")
            || q.contains("rs")
            || q.contains("data")
            || q.contains("gb")
            || q.contains("validity")
            || q.contains("recharge")
            || q.contains("under")
            || q.contains("below")
            || q.contains("less than")
            || q.contains("best plan");
    }

    // =====================================================
    // BUDGET EXTRACTION (NO ₹ REQUIRED)
    // =====================================================
    private Optional<Integer> extractBudget(String question) {

        if (question == null) return Optional.empty();

        // under 200 | below 399 | less than 500
        Pattern p = Pattern.compile("(under|below|less than)\\s*(\\d+)",
                Pattern.CASE_INSENSITIVE);
        Matcher m = p.matcher(question);

        if (m.find()) {
            return Optional.of(Integer.parseInt(m.group(2)));
        }

        // fallback: any number (200, 399, 499)
        Pattern numberOnly = Pattern.compile("\\b(\\d{2,5})\\b");
        Matcher m2 = numberOnly.matcher(question);

        if (m2.find()) {
            return Optional.of(Integer.parseInt(m2.group(1)));
        }

        return Optional.empty();
    }

    // =====================================================
    // AI CHAT (PLAN + SUPPORT + FAQ)
    // =====================================================
    @Override
    public AiChatResponseDto answerGeneralQuestion(
            String question,
            Authentication authentication) {

        try {
            boolean planQuestion = isPlanRelated(question);

            String prompt;

            if (planQuestion) {
                // ---------------- PLAN MODE ----------------
                List<Plan> allPlans = planRepository.findByActiveTrue();
                Optional<Integer> budgetOpt = extractBudget(question);

                List<Plan> filteredPlans = allPlans;

                if (budgetOpt.isPresent()) {
                    int budget = budgetOpt.get();
                    filteredPlans = allPlans.stream()
                            .filter(p -> p.getPrice() <= budget)
                            .sorted(Comparator.comparing(Plan::getPrice))
                            .collect(Collectors.toList());
                }

                StringBuilder planContext = new StringBuilder();
                for (Plan p : filteredPlans) {
                    planContext.append("""
                    - %s
                      Price: %d
                      Data: %.1f GB/day
                      Validity: %d days
                    """.formatted(
                            p.getPlanName(),
                            (int) p.getPrice(),
                            p.getDataPerDay(),
                            p.getValidity()
                    ));
                }

                prompt = """
                You are an AI assistant for THIS telecom application only.

                STRICT RULES:
                - Answer ONLY using the plans listed below
                - DO NOT mention other telecom companies
                - DO NOT invent plans or prices
                - If no plan matches, say:
                  "Based on our available plans, no plan matches this request."

                AVAILABLE PLANS:
                %s

                USER QUESTION:
                %s
                """.formatted(planContext, question);

            } else {
                // ---------------- SUPPORT / FAQ MODE ----------------
                prompt = """
                You are a professional telecom support assistant.

                You can help with:
                - FAQs
                - App usage
                - Payments & orders
                - SIM, recharge, data usage
                - Network & telecom concepts

                Rules:
                - Be clear and customer friendly
                - Do NOT invent plans or prices
                - Keep answers short and helpful

                USER QUESTION:
                %s
                """.formatted(question);
            }

            return callGroq(prompt, planQuestion ? 0.2 : 0.5);

        } catch (Exception e) {
            e.printStackTrace();
            return fallbackChat();
        }
    }

    // =====================================================
    // AI PLAN SUGGESTIONS (STRICT DB LOGIC)
    // =====================================================
    @Override
    public List<AiPlanSuggestionDto> suggestPlans(
            String question,
            Authentication authentication) {

        List<Plan> allPlans = planRepository.findByActiveTrue();
        Optional<Integer> budgetOpt = extractBudget(question);

        List<Plan> filteredPlans = allPlans;

        if (budgetOpt.isPresent()) {
            int budget = budgetOpt.get();
            filteredPlans = allPlans.stream()
                    .filter(p -> p.getPrice() <= budget)
                    .sorted(Comparator.comparing(Plan::getPrice))
                    .collect(Collectors.toList());
        }

        List<AiPlanSuggestionDto> result = new ArrayList<>();

        for (Plan p : filteredPlans) {
            AiPlanSuggestionDto dto = new AiPlanSuggestionDto();
            dto.setPlanId(p.getId());
            dto.setPlanName(p.getPlanName());
            dto.setPrice(p.getPrice());
            dto.setReason("Fits within your budget and usage needs.");
            result.add(dto);
        }

        return result;
    }

    // =====================================================
    // GROQ API CALL
    // =====================================================
    private AiChatResponseDto callGroq(String prompt, double temperature) {

        try {
            String url = "https://api.groq.com/openai/v1/chat/completions";

            Map<String, Object> body = Map.of(
                "model", "llama-3.3-70b-versatile",
                "messages", List.of(
                    Map.of("role", "system", "content", "Follow instructions strictly."),
                    Map.of("role", "user", "content", prompt)
                ),
                "temperature", temperature
            );

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);

            ResponseEntity<Map> response =
                    restTemplate.postForEntity(
                            url,
                            new HttpEntity<>(body, headers),
                            Map.class);

            Map choice = (Map) ((List<?>) response.getBody()
                    .get("choices")).get(0);

            Map message = (Map) choice.get("message");

            AiChatResponseDto dto = new AiChatResponseDto();
            dto.setAnswer(message.get("content").toString());
            return dto;

        } catch (Exception e) {
            e.printStackTrace();
            return fallbackChat();
        }
    }

    // =====================================================
    // FALLBACK
    // =====================================================
    private AiChatResponseDto fallbackChat() {
        AiChatResponseDto dto = new AiChatResponseDto();
        dto.setAnswer("AI is temporarily unavailable. Please check available plans or try again later.");
        return dto;
    }
}
