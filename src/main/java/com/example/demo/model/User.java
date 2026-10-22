
package com.example.demo.model;

public class User {

    private long userId;
    private String username;
    private String contactNo;

    public User() {
    }

    public User(long userId, String username, String contactNo) {
        this.userId = userId;
        this.username = username;
        this.contactNo = contactNo;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }
}
