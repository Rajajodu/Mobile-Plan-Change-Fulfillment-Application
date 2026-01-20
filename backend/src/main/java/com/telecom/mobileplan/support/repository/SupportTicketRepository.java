package com.telecom.mobileplan.support.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.telecom.mobileplan.support.entity.SupportTicket;

public interface SupportTicketRepository extends JpaRepository<SupportTicket, Long> {

	List<SupportTicket> findByUserIdOrderByCreatedAtDesc(Long userId);
}
