package com.example.aop.controller;

import com.example.aop.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private AdminService adminService;

    @PostMapping("/update/{pid}/{qty}")
    public String updateProduct(@PathVariable Long pid, @PathVariable int qty){
        return adminService.updateProduct(pid, qty);
    }

}
