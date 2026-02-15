package com.example.shop_db.service.impl;

import com.example.shop_db.model.Category;
import com.example.shop_db.repository.CategoryRepository;
import com.example.shop_db.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {


    private final CategoryRepository categoryRepository;


    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }


    @Override
    public Category save(Category category) {
        return categoryRepository.save(category);
    }


    @Override
    public Category findById(int id) {
        return categoryRepository.findById(id).orElse(null);

    }
    @Override
    public void  deleteById(int id){
        categoryRepository.deleteById(id );
    }

}


