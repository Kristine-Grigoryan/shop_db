package com.example.shop_db.repository;

import com.example.shop_db.model.Category;
import com.example.shop_db.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public    interface CategoryRepository extends JpaRepository<Category, Integer> {



}
