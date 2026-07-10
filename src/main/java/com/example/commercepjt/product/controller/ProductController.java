package com.example.commercepjt.product.controller;

import com.example.commercepjt.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor

public class ProductController {

    private ProductService productService;

}
