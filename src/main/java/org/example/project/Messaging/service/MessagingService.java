package org.example.project.Messaging.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.project.Messaging.entity.Conversation;
import org.example.project.Messaging.entity.Message;
import org.example.project.User.entity.User;
import org.example.project.Messaging.repository.ConversationRepository;
import org.example.project.Messaging.repository.MessageRepository;
import org.example.project.User.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MessagingService {

    private final ConversationRepository conversationRepository;
    private final UserRepository userRepository;
    private final MessageRepository messageRepository;

    // -----------------------------
    // Get all conversations for a user
    public List<Conversation> getUserConversations(Long userId) {
        return conversationRepository.findByUserId(userId);
    }

    // -----------------------------
    // Get all messages in a conversation
    public List<Message> getMessages(Long conversationId) {
        return messageRepository.findByConversationId(conversationId);
    }

    // -----------------------------
    // Send a message (creates conversation if none exists)
    @Transactional
    public Message sendMessage(Long senderId, Long receiverId, String content) {

        User sender = userRepository.findById(senderId)
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        Optional<Conversation> convOpt = conversationRepository.findByUsers(senderId, receiverId);

        Conversation conversation = convOpt.orElseGet(() -> {
            User receiver = userRepository.findById(receiverId)
                    .orElseThrow(() -> new RuntimeException("Receiver not found"));
            Conversation conv = Conversation.builder()
                    .user1(sender)
                    .user2(receiver)
                    .lastMessage(content)
                    .lastMessageTime(LocalDateTime.now())
                    .build();
            return conversationRepository.save(conv);
        });

        Message message = Message.builder()
                .conversation(conversation)
                .sender(sender)
                .content(content)
                .isRead(false)
                .createdAt(LocalDateTime.now())
                .build();

        Message savedMessage = messageRepository.save(message);

        // Update conversation last message info
        conversation.setLastMessage(content);
        conversation.setLastMessageTime(savedMessage.getCreatedAt());
        conversationRepository.save(conversation);

        return savedMessage;
    }

    // -----------------------------
    // Start or get existing conversation
    public Long getOrCreateConversation(Long userId1, Long userId2) {
        Optional<Conversation> convOpt = conversationRepository.findByUsers(userId1, userId2);
        return convOpt.orElseGet(() -> {
            User u1 = userRepository.findById(userId1)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            User u2 = userRepository.findById(userId2)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            Conversation conv = Conversation.builder()
                    .user1(u1)
                    .user2(u2)
                    .lastMessage("")
                    .lastMessageTime(LocalDateTime.now())
                    .build();
            return conversationRepository.save(conv);
        }).getId();
    }

    // -----------------------------
    // Count unread messages for a user
    public Long countUnreadMessages(Long conversationId, Long userId) {
        return messageRepository.countUnreadMessages(conversationId, userId);
    }

    // -----------------------------
    // Mark messages as read
    @Transactional
    public void markMessagesAsRead(Long conversationId, Long userId) {
        List<Message> messages = messageRepository.findByConversationId(conversationId);
        for (Message m : messages) {
            if (!m.getSender().getId().equals(userId) && !m.getIsRead()) {
                m.setIsRead(true);
                messageRepository.save(m);
            }
        }
    }
}

