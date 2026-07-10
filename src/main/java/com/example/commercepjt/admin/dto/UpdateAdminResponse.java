package com.example.commercepjt.admin.dto;

import lombok.Getter;

@Getter

public class UpdateAdminResponse {

    private final String adminName;
    private final String email;
    private final String password;
    private final String tel;

    public UpdateAdminResponse(String adminName, String email, String password, String tel) {
        this.adminName = adminName;
        this.email = email;
        this.password = password;
        this.tel = tel;
    }
}
