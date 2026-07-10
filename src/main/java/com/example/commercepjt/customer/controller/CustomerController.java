package com.example.commercepjt.customer.controller;

import com.example.commercepjt.customer.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor

public class CustomerController {

    private CustomerService customerService;

}
