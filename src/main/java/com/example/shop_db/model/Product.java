package com.example.shop_db.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name= "product")
public class Product {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;
    private double price;

    @Column(columnDefinition = "TEXT")
    private String description;
    private  String pictureName;

    @Column(name="created_at")
    private LocalDateTime createdAt;

@ManyToOne
 private  Category category;

@ManyToOne
 private User user;


}
