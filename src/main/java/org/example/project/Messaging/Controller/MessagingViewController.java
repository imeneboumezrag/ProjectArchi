package org.example.project.Messaging.Controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MessagingViewController {

    /**
     * Returns the messaging page (inbox)
     * Frontend will use REST + WebSocket from here
     */
    @GetMapping("/messages")
    public String messagesPage() {
        return "Auth/messages"; // path to your HTML/Thymeleaf template
    }
}

