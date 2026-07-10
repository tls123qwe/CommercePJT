package com.example.commercepjt.admin.dto;

import lombok.Getter;

@Getter

public class GetAdminResponse {

    private final String adminName;
    private final String email;
    private final String password;
    private final String tel;

    public GetAdminResponse(String adminName, String email, String password, String tel) {
        this.adminName = adminName;
        this.email = email;
        this.password = password;
        this.tel = tel;
    }
}
