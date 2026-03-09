package com.qrauth.qr_auth_server.service;

import com.qrauth.qr_auth_server.model.QrSession;
import com.qrauth.qr_auth_server.repositary.QrSessionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class QrSessionService {

    private final QrSessionRepository repository;

    public QrSessionService(QrSessionRepository repository) {
        this.repository = repository;
    }

    //Create session
    public QrSession createSession() {

        QrSession session = new QrSession();

        session.setSessionId(UUID.randomUUID().toString());
        session.setStatus("PENDING");
        session.setCreatedAt(LocalDateTime.now());
        session.setExpiresAt(LocalDateTime.now().plusSeconds(60));

        return repository.save(session);
    }

    //Session approval or expire
    public QrSession approveSession(String sessionId) {

        QrSession session = repository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));

        if(session.getExpiresAt().isBefore(LocalDateTime.now())){
            session.setStatus("EXPIRED");
        } else {
            session.setStatus("APPROVED");
        }

        return repository.save(session);
    }

    //To get the status of the session
    public QrSession getSession(String sessionId){

        QrSession session = repository.findById(sessionId)
                    .orElseThrow(() -> new RuntimeException("Session not found"));

        if(session.getExpiresAt().isBefore(LocalDateTime.now())) {
            session.setStatus("EXPIRED");
        }
        return session;
    }
}