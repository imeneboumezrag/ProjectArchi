package org.example.project.Messaging.Controller;

import lombok.RequiredArgsConstructor;
import org.example.project.Messaging.entity.Conversation;
import org.example.project.Messaging.entity.Message;
import org.example.project.Auth.security.CustomUserDetails;
import org.example.project.Messaging.service.MessagingService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class MessagingRestController {

    private final MessagingService messagingService;

    /**
     * Get all conversations for current user
     */
    @GetMapping("/conversations")
    public ResponseEntity<List<Map<String, Object>>> getConversations(Authentication authentication) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        Long myId = userDetails.getUserId();

        List<Conversation> conversations = messagingService.getUserConversations(myId);

        List<Map<String, Object>> response = conversations.stream().map(conv -> {
            var other = conv.getUser1().getId().equals(myId) ? conv.getUser2() : conv.getUser1();
            Long unread = messagingService.countUnreadMessages(conv.getId(), myId);

            Map<String, Object> map = new HashMap<>();
            map.put("id", conv.getId());
            map.put("otherUserId", other.getId());
            map.put("otherUserName", other.getUserName());
            map.put("otherUserProfileImage", other.getProfileImageUrl());
            map.put("lastMessage", conv.getLastMessage());
            map.put("lastMessageTime", conv.getLastMessageTime());
            map.put("unreadCount", unread);

            return map;
        }).toList();

        return ResponseEntity.ok(response);
    }

    /**
     * Get all messages in a conversation
     */
    @GetMapping("/conversation/{conversationId}")
    public ResponseEntity<List<Map<String, Object>>> getMessages(@PathVariable Long conversationId,
                                                                 Authentication authentication) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        Long myId = userDetails.getUserId();

        List<Message> messages = messagingService.getMessages(conversationId);
        messagingService.markMessagesAsRead(conversationId, myId);

        List<Map<String, Object>> response = messages.stream().map(msg -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", msg.getId());
            map.put("content", msg.getContent());
            map.put("createdAt", msg.getCreatedAt());
            map.put("isMine", msg.getSender().getId().equals(myId));
            map.put("senderName", msg.getSender().getUserName());
            return map;
        }).toList();

        return ResponseEntity.ok(response);
    }

    /**
     * Start a conversation or get existing
     */
    @PostMapping("/start/{userId}")
    public ResponseEntity<Long> startConversation(@PathVariable Long userId,
                                                  Authentication authentication) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        Long myId = userDetails.getUserId();

        Long conversationId = messagingService.getOrCreateConversation(myId, userId);
        return ResponseEntity.ok(conversationId);
    }
}
