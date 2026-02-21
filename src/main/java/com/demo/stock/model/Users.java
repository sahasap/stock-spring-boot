package com.demo.stock.model;

public class Users {
    private String student_id;
    private String userName;
    private String gmail;
    private String password;
    private String date;

    public Users(String student_id, String userName, String gmail, String password, String date) {
        this.student_id = student_id;
        this.userName = userName;
        this.gmail = gmail;
        this.password = password;
        this.date = date;
    }

    // Getter methods
    public String getStudentId() { return student_id; }
    public String getUserName() { return userName; }
    public String getGmail() { return gmail; }
    public String getPassword() { return password; }
    public String getDate() { return date; }
}