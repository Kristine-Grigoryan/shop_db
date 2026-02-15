package com.example.shop_db.repository;

import com.example.shop_db.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

  public    interface UserRepository extends JpaRepository<User, Integer> {


      Optional<User> findByUsername(String username);

  }


