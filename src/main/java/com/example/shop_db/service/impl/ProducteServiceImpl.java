package com.example.shop_db.service.impl;

import com.example.shop_db.model.Category;
import com.example.shop_db.model.Product;
import com.example.shop_db.model.User;
import com.example.shop_db.repository.ProductRepository;
import com.example.shop_db.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.ssl.SslProperties;
import org.springframework.stereotype.Service;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Service
    @RequiredArgsConstructor
    public class ProducteServiceImpl implements ProductService {

        private final ProductRepository productRepository;

        @Value("${shop_db.upload.image.directory.path}")
        private  String imageDirectoryPath;

        @Override
        public List<Product> findAll() {
            return productRepository.findAll();
        }

        @Override
        public Product save(Product product, MultipartFile multipartFile) {
            if (multipartFile != null && !multipartFile.isEmpty()) {
                String fileName = System.currentTimeMillis() + "_" + multipartFile.getOriginalFilename();
                File file = new File(imageDirectoryPath + fileName);
                try {
                    multipartFile.transferTo(file);
                    product.setPictureName(fileName);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            return productRepository.save(product);
        }

        @Override
        public List<Product> findByCategory(Category category) {
            return productRepository.findByCategory(category);
        }

        @Override
        public List<Product> findByUser(User user) {
            return productRepository.findByUser(user);
        }
    }
