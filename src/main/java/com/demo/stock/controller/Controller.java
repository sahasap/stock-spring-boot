package com.demo.stock.controller;

import com.demo.stock.model.Users;
import com.demo.stock.service.UService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class Controller { 

    private final UService service;

    public Controller(UService service) {
        this.service = service;
    }

    @GetMapping
    public List<Users> getUsers() {
        return service.getUsers();
    }

    @GetMapping("/{student_id}")
    public Users getUser(@PathVariable("student_id") String studentId) {
        return service.getUserByStudentId(studentId);
    }
}