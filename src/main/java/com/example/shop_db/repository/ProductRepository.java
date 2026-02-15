package com.example.shop_db.repository;

import com.example.shop_db.model.Category;
import com.example.shop_db.model.Product;
import com.example.shop_db.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public    interface ProductRepository extends JpaRepository<Product, Integer> {

  @Query("select p from Product p join p.category cg where cg = :category")
  List<Product> findByCategory(Category category);

  List<Product> findByUser(User user);
}


