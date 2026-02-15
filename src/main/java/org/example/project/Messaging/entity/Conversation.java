package org.example.project.Messaging.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.project.User.entity.User;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table( name= "conversations", indexes = {
        @Index(name="idx_user1", columnList= "user1_id"),
        @Index(name="idx_user2", columnList = "user2_id")
})
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Conversation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user1_id", nullable = false)
    private User user1;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user2_id", nullable = false)
    private User user2;
    @Column
    private String lastMessage;
    @Column
    private LocalDateTime lastMessageTime;
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;
   public boolean containUser(Long userId){
       return user1.getId().equals(userId) || user2.getId().equals(userId);
   }
   public User getOtherUser(Long currentUserId){
       return user1.getId().equals(currentUserId) ? user2 : user1;
   }

}
