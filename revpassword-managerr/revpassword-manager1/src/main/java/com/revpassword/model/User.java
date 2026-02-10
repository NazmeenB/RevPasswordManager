package com.revpassword.model;

import java.sql.Timestamp;

public class User {

    private int userId;
    private String name;
    private String email;
    private String masterPasswordHash;
    private Timestamp createdAt;

    public User() {}

    public User(String name, String email, String masterPasswordHash) {
        this.name = name;
        this.email = email;
        this.masterPasswordHash = masterPasswordHash;
    }

    // getters & setters
    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getMasterPasswordHash() {
        return masterPasswordHash;
    }
    public void setMasterPasswordHash(String masterPasswordHash) {
        this.masterPasswordHash = masterPasswordHash;
    }
    public Timestamp getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
