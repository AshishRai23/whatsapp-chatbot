package com.example.demo.service;

import com.example.demo.model.MessageRequest;
import com.example.demo.model.MessageResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;


@Service
public class WhatsAppService {
    public MessageResponse processMessage(MessageRequest messageRequest) {
        String reply;

        if ("Hi".equalsIgnoreCase(messageRequest.getMessage())) {
            reply = "Hello";
        } else if ("Bye".equalsIgnoreCase(messageRequest.getMessage())) {
            reply = "Goodbye";
        } else {
            reply = "Unknown message";
        }
        return new MessageResponse(reply);
    }
}
