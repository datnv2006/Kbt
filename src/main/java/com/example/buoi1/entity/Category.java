package com.example.buoi1.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "category")
public class Category {
      @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
      @Column(name = "category_code")
    private String categoryCode;
      @Column(name = "category_name")
    private String categoryName;
}
