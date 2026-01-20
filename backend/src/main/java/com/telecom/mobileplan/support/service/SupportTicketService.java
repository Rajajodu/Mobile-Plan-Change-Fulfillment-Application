package com.telecom.mobileplan.support.service;

import com.telecom.mobileplan.support.dto.CreateTicketRequestDto;
import com.telecom.mobileplan.support.dto.TicketResponseDto;

import java.util.List;

public interface SupportTicketService {

    TicketResponseDto createTicket(CreateTicketRequestDto request);

    List<TicketResponseDto> getMyTickets(Long userId);
}
