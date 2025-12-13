package org.example.project.Announce.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="Sub_Category" )
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int subCategoryId;

    @NotBlank
    private String subName;
    //category
    @ManyToOne(fetch =FetchType.LAZY)
    @JoinColumn(name="category_id" , nullable = false)
    private Category category;
    //announce
}
