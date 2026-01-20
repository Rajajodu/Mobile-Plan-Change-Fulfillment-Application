package com.telecom.mobileplan.support.service;

import com.telecom.mobileplan.support.dto.CreateTicketRequestDto;
import com.telecom.mobileplan.support.dto.TicketResponseDto;
import com.telecom.mobileplan.support.entity.SupportTicket;
import com.telecom.mobileplan.support.repository.SupportTicketRepository;
import com.telecom.mobileplan.user.entity.User;
import com.telecom.mobileplan.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupportTicketServiceImpl implements SupportTicketService {

    private final SupportTicketRepository ticketRepo;
    private final UserRepository userRepo;

    public SupportTicketServiceImpl(
            SupportTicketRepository ticketRepo,
            UserRepository userRepo) {
        this.ticketRepo = ticketRepo;
        this.userRepo = userRepo;
    }

    @Override
    public TicketResponseDto createTicket(CreateTicketRequestDto request) {

        User user = userRepo.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        SupportTicket ticket = new SupportTicket();
        ticket.setUser(user);
        ticket.setSubject(request.getSubject());
        ticket.setDescription(request.getDescription());

        ticketRepo.save(ticket);

        return mapToDto(ticket);
    }

    @Override
    public List<TicketResponseDto> getMyTickets(Long userId) {

        return ticketRepo.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    private TicketResponseDto mapToDto(SupportTicket ticket) {

        TicketResponseDto dto = new TicketResponseDto();
        dto.setTicketId(ticket.getId());
        dto.setSubject(ticket.getSubject());
        dto.setStatus(ticket.getStatus().name());
        dto.setCreatedAt(ticket.getCreatedAt());

        return dto;
    }
}
