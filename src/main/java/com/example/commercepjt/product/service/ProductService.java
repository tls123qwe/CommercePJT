package com.example.commercepjt.product.service;

import com.example.commercepjt.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class ProductService {

    private ProductRepository productRepository;

}
