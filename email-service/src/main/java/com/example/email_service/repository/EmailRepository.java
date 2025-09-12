package com.example.email_service.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.email_service.domain.EmailModel;

public interface EmailRepository extends JpaRepository<EmailModel, UUID> {
    
}
