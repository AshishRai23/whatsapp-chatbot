package com.example.demo.controller;

import com.example.demo.model.MessageRequest;
import com.example.demo.model.MessageResponse;
import com.example.demo.service.WhatsAppService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/webhook")
public class WebhookController {
    @Autowired
    private WhatsAppService whatsAppService;

    @PostMapping
    public ResponseEntity<MessageResponse> receiveMessage(@RequestBody MessageRequest messageRequest) {
        
        try {
            if (messageRequest == null || messageRequest.getSender() == null || messageRequest.getMessage() == null) {
                return ResponseEntity.badRequest().build();
            }

            MessageResponse response = whatsAppService.processMessage(messageRequest);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
