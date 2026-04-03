package com.example.aop.service;

import com.example.aop.dto.ProductDao;
import com.example.aop.entity.AuditLog;
import com.example.aop.entity.Order;
import com.example.aop.entity.Product;
import com.example.aop.exception.InsuffitientQuantityException;
import com.example.aop.exception.InvalidUserException;
import com.example.aop.exception.ProductNotFoundException;
import com.example.aop.repository.AuditRepository;
import com.example.aop.repository.OrderRepository;
import com.example.aop.repository.ProductRepository;
import com.example.aop.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final AuditRepository auditRepository;

    public UserService(UserRepository userRepository, ProductRepository productRepository, OrderRepository orderRepository, AuditRepository auditRepository){
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.auditRepository = auditRepository;
    }

    @Transactional
    public String  placeOrder(List<ProductDao> productList, Long id) {
        LocalDateTime start = LocalDateTime.now();

        //check if user with that id exists
        userRepository.findById(id).orElseThrow(()-> new InvalidUserException("User with this id is not present"));

        //For each product in the list we will need to reduce its quantity
        for (ProductDao product: productList){
            int productQuantity = product.getQty();

            //now I will need to call product repository and reduce the quantity
            //check if the product with that id exist
            Product originalProduct = productRepository.findById(product.getProductID()).
                    orElseThrow(() -> new ProductNotFoundException("Product with this id doesn't exists"));

            //check if the quantity and be served
            if(product.getQty() > originalProduct.getQty()){
                throw new InsuffitientQuantityException("Required quantity of product is not available");
            }

            //reduce the quantity of that product
            originalProduct.setQty(originalProduct.getQty() - productQuantity);
            //Update the original product
            productRepository.save(originalProduct);

        }

        //Add entry in order table
        Order order = new Order();
        order.setPlacedAt(LocalDateTime.now());
        order.setStatus("PLACED");
        order.setUser(userRepository.findById(id).orElseThrow(() -> new InvalidUserException("User with this id doesn't exists")));

        orderRepository.save(order);
        LocalDateTime end = LocalDateTime.now();

        //save audit
        AuditLog auditLog = new AuditLog();
        auditLog.setUser_id(1);
        auditLog.setOperation("ORDER PLACED");
        auditLog.setStartTime(start);
        auditLog.setEndTime(end);
        auditRepository.save(auditLog);


        return "Order Placed Successfully";
    }
@Transactional
    public String cancelOrder(Long userId, Long orderId) {
        LocalDateTime start = LocalDateTime.now();
        //check user and order exist
        userRepository.findById(userId).orElseThrow(() -> new InvalidUserException("User not exist"));
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not exists"));

        //change order status
        order.setStatus("CANCELED");
        orderRepository.save(order);

        LocalDateTime end = LocalDateTime.now();

        //add audit
        //save audit
        AuditLog auditLog = new AuditLog();
        auditLog.setUser_id(1);
        auditLog.setOperation("ORDER CANCELED");
        auditLog.setStartTime(start);
        auditLog.setEndTime(end);
        auditRepository.save(auditLog);


        return "Order cancel done";
    }
}
