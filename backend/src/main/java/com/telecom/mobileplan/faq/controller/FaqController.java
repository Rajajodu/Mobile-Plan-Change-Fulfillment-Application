package com.telecom.mobileplan.faq.controller;

import com.telecom.mobileplan.faq.dto.FaqResponseDto;
import com.telecom.mobileplan.faq.service.FaqService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/faqs")
public class FaqController {

    private final FaqService service;

    public FaqController(FaqService service) {
        this.service = service;
    }

    // GET ALL FAQs
    @GetMapping
    public List<FaqResponseDto> getAllFaqs() {
        return service.getAllFaqs();
    }

    // GET FAQs BY CATEGORY
    @GetMapping("/category/{category}")
    public List<FaqResponseDto> getFaqsByCategory(
            @PathVariable String category) {
        return service.getFaqsByCategory(category);
    }
}
