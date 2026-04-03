package com.example.aop.service;

import com.example.aop.entity.AuditLog;
import com.example.aop.entity.Product;
import com.example.aop.repository.AuditRepository;
import com.example.aop.repository.OrderRepository;
import com.example.aop.repository.ProductRepository;
import com.example.aop.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final AuditRepository auditRepository;

    public AdminService(UserRepository userRepository, ProductRepository productRepository, OrderRepository orderRepository, AuditRepository auditRepository){
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.auditRepository = auditRepository;
    }

    @Transactional
    public String updateProduct(Long pid, int qty) {
        LocalDateTime start = LocalDateTime.now();
        //check product exists
        Product product = productRepository.findById(pid).orElseThrow(() -> new RuntimeException("Product not exisyts"));
        //qty>0 and then save
        if(qty > 0){
            product.setQty(qty);
            productRepository.save(product);
        }

        LocalDateTime end = LocalDateTime.now();

        AuditLog auditLog = new AuditLog();
        auditLog.setOperation("UPDATION");
        auditLog.setStartTime(start);
        auditLog.setEndTime(end);

        auditRepository.save(auditLog);

        return "Product Updated Successful";
    }
}
