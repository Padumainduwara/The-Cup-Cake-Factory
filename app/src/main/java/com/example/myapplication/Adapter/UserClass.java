package com.example.myapplication.Adapter;

public class UserClass {

    private String UserId;
    private String Password;
    private String UserType;

    public UserClass(String userId, String password, String confirmPassword, String userType) {
        UserId = userId;
        Password = password;
        UserType = userType;
    }

    public UserClass() {
    }

    public String getUserId() {
        return UserId;
    }

    public void setUserId(String userId) {
        UserId = userId;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }


    public String getUserType() {
        return UserType;
    }

    public void setUserType(String userType) {
        UserType = userType;
    }
}

