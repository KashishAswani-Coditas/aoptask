package com.example.aop.controller;

import com.example.aop.dto.ProductDao;
import com.example.aop.entity.Product;
import com.example.aop.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/place_order/{id}")
    public String placeOrder( @PathVariable Long id, @RequestBody List<ProductDao> productList){
        return userService.placeOrder(productList, id);
    }

    @PostMapping("/cancel_order/{user_id}/{order_id}")
    public String cancelOrder(@PathVariable Long user_id, @PathVariable Long order_id){
        return userService.cancelOrder(user_id, order_id);
    }

}
