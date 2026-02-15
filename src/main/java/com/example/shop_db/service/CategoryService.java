package com.example.shop_db.service;

import com.example.shop_db.model.Category;
import org.springframework.stereotype.Service;

import java.util.List;
 @Service
  public  interface CategoryService {


    List<Category> findAll();

    Category save (Category category);

    Category findById(int id);

    void deleteById(int id) ;


}



