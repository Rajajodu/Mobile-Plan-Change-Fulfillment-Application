package com.telecom.mobileplan.faq.service;

import com.telecom.mobileplan.faq.dto.FaqResponseDto;

import java.util.List;

public interface FaqService {

    List<FaqResponseDto> getAllFaqs();

    List<FaqResponseDto> getFaqsByCategory(String category);
}
