package com.example.commercepjt.admin.controller;

import com.example.commercepjt.admin.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor

public class AdminController {

    private AdminService adminService;

}
