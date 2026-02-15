package com.example.shop_db.service;

import com.example.shop_db.model.Category;
import com.example.shop_db.model.Product;
import com.example.shop_db.model.User;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
@Service
public interface ProductService {


    List<Product> findAll();

    Product save(Product product, MultipartFile multipartFile);

    List<Product> findByCategory(Category category);

    List<Product> findByUser(User user);


}

