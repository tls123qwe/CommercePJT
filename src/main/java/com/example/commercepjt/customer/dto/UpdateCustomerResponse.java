package com.example.commercepjt.customer.dto;

import lombok.Getter;

@Getter

public class UpdateCustomerResponse {

    private final String customerName;
    private final String email;
    private final String password;
    private final String tel;

    public UpdateCustomerResponse(String customerName, String email, String password, String tel) {
        this.customerName = customerName;
        this.email = email;
        this.password = password;
        this.tel = tel;
    }
}
