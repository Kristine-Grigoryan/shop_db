package com.example.shop_db.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

     @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Entity
    @Table(name = "user")
    public class User {


         @Id
         @GeneratedValue(strategy = GenerationType.IDENTITY)
         private Integer id;

         private String name;
         private String surname;
         private String email;
         private String username;
         private String password;
         @Enumerated(value = EnumType.STRING)
         private UserType userType;


     }

