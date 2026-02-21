package com.demo.stock.repository;

import com.demo.stock.model.Users;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class Repo {

    private final JdbcTemplate jdbcTemplate;

    // ชื่อ Constructor ต้องเหมือนชื่อ Class
    public Repo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Users> findAll() {
        String sql = "SELECT student_id, user_name, gmail, password, date FROM \"user\"";
        return jdbcTemplate.query(sql, (rs, rowNum) -> new Users(
            rs.getString("student_id"),
            rs.getString("user_name"),
            rs.getString("gmail"),
            rs.getString("password"),
            rs.getString("date")
        ));
    }

    public Users findByStudentId(String studentId) {
        String sql = "SELECT student_id, user_name, gmail, password, date FROM \"user\" WHERE student_id = ?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> new Users(
            rs.getString("student_id"),
            rs.getString("user_name"),
            rs.getString("gmail"),
            rs.getString("password"),
            rs.getString("date")
        ), studentId);
    }
}