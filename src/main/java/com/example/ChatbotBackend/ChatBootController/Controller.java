package com.example.ChatbotBackend.ChatBootController;

import com.example.ChatbotBackend.Model.Message;
import com.example.ChatbotBackend.Model.Reply;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    Logger logger = LoggerFactory.getLogger(Controller.class);

    @PostMapping("/webhook")
    public ResponseEntity<Reply> handleMessage(@RequestBody Message message) {
        String userMessage = message.getMessage();

        logger.info("Message Come From Client");

        if (userMessage.trim().toLowerCase().equals("hi")) {
            return ResponseEntity.status(200).body(new Reply("Hello"));
        } else if (userMessage.trim().toLowerCase().equals("bye")) {
            return ResponseEntity.status(200).body(new Reply("Good Bye"));
        } else if (userMessage == null) {
            return ResponseEntity.status(404).body(new Reply("Not message Found"));
        }

        return ResponseEntity.status(404).body(new Reply("Child Bot Is In Between Of  Getting Build"));

    }
}