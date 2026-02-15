package org.example.project.Messaging.Controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.project.Messaging.entity.Message;
import org.example.project.Auth.security.CustomUserDetails;
import org.example.project.Messaging.service.MessagingService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
@RequiredArgsConstructor
@Slf4j
public class MessageWebSocketController {

    private final MessagingService messagingService;
    private final SimpMessagingTemplate messagingTemplate;

    /**
     * Frontend sends JSON: { "recipientId": 5, "content": "Hello" }
     */
    @MessageMapping("/chat.send")
    public void sendMessage(@Payload Map<String, Object> payload,
                            Authentication authentication) {

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        Long senderId = userDetails.getUserId();
        Long recipientId = Long.valueOf(payload.get("recipientId").toString());
        String content = payload.get("content").toString();

        // Save message
        Message message = messagingService.sendMessage(senderId, recipientId, content);

        // Prepare map for frontend
        Map<String, Object> msgMap = Map.of(
                "id", message.getId(),
                "content", message.getContent(),
                "createdAt", message.getCreatedAt(),
                "isMine", true,
                "senderName", message.getSender().getUserName()
        );

        // Broadcast to conversation topic
        messagingTemplate.convertAndSend(
                "/topic/messages/" + message.getConversation().getId(),
                (Object) msgMap
        );


        log.info("Message sent from {} to {} in conversation {}", senderId, recipientId, message.getConversation().getId());
    }
}



