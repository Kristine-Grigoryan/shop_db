package com.example.shop_db.repository;

import com.example.shop_db.model.Category;
import com.example.shop_db.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public    interface CommentRepository extends JpaRepository<Comment, Integer> {

 List<Comment>findAllByProduct_Id(int productId);

}
