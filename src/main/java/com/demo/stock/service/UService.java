package com.demo.stock.service;

import com.demo.stock.model.Users;
import com.demo.stock.repository.Repo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UService { 

    private final Repo repository;

    public UService(Repo repository) {
        this.repository = repository;
    }

    public List<Users> getUsers() {
        return repository.findAll();
    }

    public Users getUserByStudentId(String studentId) {
        return repository.findByStudentId(studentId);
    }
}