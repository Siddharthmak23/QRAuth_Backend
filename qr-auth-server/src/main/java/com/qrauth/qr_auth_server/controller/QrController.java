package com.qrauth.qr_auth_server.controller;


import com.qrauth.qr_auth_server.dto.ApproveRequest;
import com.qrauth.qr_auth_server.model.QrSession;
import com.qrauth.qr_auth_server.service.QrSessionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/qr")
public class QrController {

    private final QrSessionService service;

    public QrController(QrSessionService service) {
        this.service = service;
    }

    @PostMapping("/create-session")
    public QrSession createSession() {
        return service.createSession();
    }

    @PostMapping("/approve")
    public QrSession approve(@RequestBody ApproveRequest request){
        return service.approveSession(request.getSessionId());
    }

    @GetMapping("/status/{sessionId}")
    public QrSession status(@PathVariable String sessionId){
        return service.getSession(sessionId);
    }
}