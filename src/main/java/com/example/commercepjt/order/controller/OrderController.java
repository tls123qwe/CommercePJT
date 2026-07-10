package com.example.commercepjt.order.controller;

import com.example.commercepjt.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor

public class OrderController {

    private OrderService orderService;

}
