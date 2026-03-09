package com.qrauth.qr_auth_server.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "qr_sessions")
public class QrSession {

    @Id
    private String sessionId;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;

}