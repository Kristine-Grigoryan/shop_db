package com.example.shop_db.service;

import com.example.shop_db.model.Category;
import com.example.shop_db.model.User;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;
@Service
public interface UserService {

    void save(User user);

    Optional<User> findByUsername(String username);


    User findById(Integer userId);

     List<User>  findAll();
}


