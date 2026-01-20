package com.telecom.mobileplan.support.controller;

import com.telecom.mobileplan.support.dto.CreateTicketRequestDto;
import com.telecom.mobileplan.support.dto.TicketResponseDto;
import com.telecom.mobileplan.support.service.SupportTicketService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/support/tickets")
public class SupportTicketController {

    private final SupportTicketService service;

    public SupportTicketController(SupportTicketService service) {
        this.service = service;
    }

    // CREATE SUPPORT TICKET
    @PostMapping
    public TicketResponseDto createTicket(
            @RequestBody CreateTicketRequestDto request) {
        return service.createTicket(request);
    }

    // VIEW MY TICKETS
    @GetMapping("/{userId}")
    public List<TicketResponseDto> getMyTickets(
            @PathVariable Long userId) {
        return service.getMyTickets(userId);
    }
}
