package com.example.shop_db.model;
import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity
@Table(name= "category")
public class Category {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;


        private String name;
}