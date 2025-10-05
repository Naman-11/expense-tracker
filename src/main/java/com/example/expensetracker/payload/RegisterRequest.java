package com.example.expensetracker.payload;

import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String password;
}
