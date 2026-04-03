package com.example.aop.controller;

import com.example.aop.entity.AuditLog;
import com.example.aop.repository.AuditRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/officer")
public class OfficerController {

    @Autowired
    private AuditRepository auditRepository;

    @GetMapping("/get_logs")
    public List<AuditLog> getLogs(){
        return auditRepository.findAll();
    }
}
