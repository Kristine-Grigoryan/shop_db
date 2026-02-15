package com.example.shop_db.controller;

import com.example.shop_db.model.Category;
import com.example.shop_db.model.Product;
import com.example.shop_db.model.User;
import com.example.shop_db.repository.CategoryRepository;
import com.example.shop_db.repository.ProductRepository;
import com.example.shop_db.repository.UserRepository;
import com.example.shop_db.service.CategoryService;
import com.example.shop_db.service.ProductService;
import com.example.shop_db.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;


import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class ProductController {


     private final ProductService productService;
     private final CategoryService categoryService;
     private final UserService userService;

     @GetMapping("/products")
     public String products(ModelMap modelMap,
                            @RequestParam(value = "userId", required = false) Integer userId,
                            @RequestParam(value = "categoryid", required = false) Integer categoryId) {
          List<Product> result;
          if (userId != null) {
               User user = userService.findById(userId);
               result = productService.findByUser(user);
          } else if (categoryId != null) {

               Category category = categoryService.findById(categoryId);
               result = productService.findByCategory(category);
          } else {
               result = productService.findAll();

          }
          modelMap.addAttribute("products", result);

          return "products";
     }

     @GetMapping("/products/add")
     public String addProductPage(ModelMap modelMap) {
          modelMap.addAttribute("category", categoryService.findAll());
          modelMap.addAttribute("users", userService.findAll());
          return "addProduct";
     }


     @PostMapping("/product/add")
     public String addProduct(@ModelAttribute Product product,
                              @RequestParam("pic") MultipartFile multipartFile) {
          productService.save(product, multipartFile);
          return "redirect:/products";
     }

}


