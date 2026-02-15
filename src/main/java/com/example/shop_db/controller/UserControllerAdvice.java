package com.example.shop_db.controller;

import com.example.shop_db.model.User;
import com.example.shop_db.service.impl.security.SpringUser;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class UserControllerAdvice {

    @ModelAttribute("user")
    public User getUser(@AuthenticationPrincipal SpringUser springUser) {
        if (springUser == null) {
            return null;
        }
        return (User) springUser.getUser();
    }
}