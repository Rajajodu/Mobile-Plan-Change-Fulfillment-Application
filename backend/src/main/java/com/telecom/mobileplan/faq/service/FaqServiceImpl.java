package com.telecom.mobileplan.faq.service;

import com.telecom.mobileplan.faq.dto.FaqResponseDto;
import com.telecom.mobileplan.faq.entity.Faq;
import com.telecom.mobileplan.faq.repository.FaqRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FaqServiceImpl implements FaqService {

    private final FaqRepository faqRepo;

    public FaqServiceImpl(FaqRepository faqRepo) {
        this.faqRepo = faqRepo;
    }

    @Override
    public List<FaqResponseDto> getAllFaqs() {
        return faqRepo.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<FaqResponseDto> getFaqsByCategory(String category) {
        return faqRepo.findByCategoryIgnoreCase(category)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    private FaqResponseDto mapToDto(Faq faq) {

        FaqResponseDto dto = new FaqResponseDto();
        dto.setCategory(faq.getCategory());
        dto.setQuestion(faq.getQuestion());
        dto.setAnswer(faq.getAnswer());

        return dto;
    }
}
