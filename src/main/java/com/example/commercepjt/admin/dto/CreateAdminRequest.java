package com.example.commercepjt.admin.dto;

import lombok.Getter;

@Getter

public class CreateAdminRequest {

    private String adminName;
    private String email;
    private String password;
    private String tel;

}
