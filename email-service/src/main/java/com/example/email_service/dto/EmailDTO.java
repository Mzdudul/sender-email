package com.example.email_service.dto;

import java.util.UUID;

public record EmailDTO(
    UUID id,
    String subject,
    String body
){

}

