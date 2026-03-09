package com.qrauth.qr_auth_server.repositary;

import com.qrauth.qr_auth_server.model.QrSession;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface QrSessionRepository extends MongoRepository<QrSession, String> {
}