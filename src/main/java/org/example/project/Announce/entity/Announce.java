package org.example.project.Announce.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.project.User.entity.Client;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name="Announce" ,
indexes = {
        @Index(name = "idx_category" , columnList= "category_id"),
        @Index(name="idx_wilaya" , columnList= "wilaya"),
        @Index(name="idx_statut" , columnList= "statut"),
        @Index(name="idx_date_creation" , columnList= "date_creation")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Announce {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Size(min = 2, message = "title must contain more the 2 characters")
    @Column(nullable = false, length = 255)
    @NotBlank
    private String title;

    @Column(columnDefinition = "TEXT", nullable = false)
    @NotBlank
    private String description;

    @Column(nullable = true, precision = 10, scale = 2)
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_price", length = 30)
    private TypePrice typePrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = true, length = 40)
    private ProductStatus status;

    @Column(nullable = false , length = 50)
    private String wilaya;

    @Column(nullable = false , length = 100)
    private String commune;

    @Column(length = 500)
    private String fullAddress;

    @CreationTimestamp
    @Column(name="creation_date", nullable = false , updatable = false)
    private LocalDateTime creationDate;

//vendeur
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name="client_id" , nullable = false )
    private Client client;
//subcategory
    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name="sub_category_id" , nullable = false )
    private SubCategory subCategory;
    //image
    @OneToMany(mappedBy = "announce", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Image> images = new ArrayList<>();
    public List<Image> getImages() {
        return images;
    }
    public void addImage(Image image) {
        images.add(image);
        image.setAnnounce(this);
    }
    public void removeImage(Image image) {
        images.remove(image);
        image.setAnnounce(null);
    }


//statistique
    //option premium
}
enum TypePrice {
    FIXE,
    NEGOCIABE
}
enum ProductStatus {
    NEUF,
    OCCASION,
    BON_ETAT,
    TRES_BON_ETAT
}
