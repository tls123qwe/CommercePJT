package com.example.commercepjt.order.service;

import com.example.commercepjt.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class OrderService {

    private OrderRepository orderRepository;

}
