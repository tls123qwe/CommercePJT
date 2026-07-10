package com.example.commercepjt.customer.dto;

import lombok.Getter;

@Getter

public class CreateCustomerRequest {

    private String customerName;
    private String email;
    private String password;
    private String tel;

}
