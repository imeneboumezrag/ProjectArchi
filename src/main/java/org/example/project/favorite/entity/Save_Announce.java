package org.example.project.favorite.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.project.Announce.entity.Announce;
import org.example.project.User.entity.User;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name="Save_Announce")

public class Save_Announce {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int saveId;

    @ManyToOne(fetch = FetchType.LAZY )
    @JoinColumn(name="id_user" , nullable = false )
    private User user;

    @ManyToOne(fetch = FetchType.LAZY )
    @JoinColumn(name="id_announce" , nullable = false )
    private Announce announce;
}
