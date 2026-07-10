package com.example.commercepjt.admin.service;

import com.example.commercepjt.admin.repository.AdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class AdminService {

    private AdminRepository adminRepository;

}
