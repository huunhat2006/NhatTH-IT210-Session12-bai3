package com.restaurant.it210session12bai3.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class HospitalConfig {

    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hotline;

    @PostConstruct
    public void init() {
        System.out.println("Hospital Name: " + hospitalName);
        System.out.println("Hotline: " + hotline);
    }
}

// Phần 1 – Phân tích
// Dễ thay đổi: chỉ sửa 1 file
// Tách môi trường: dev / test / prod dùng config khác nhau
// Code sạch hơn: không lẫn config
// Dễ quản lý: gom tất cả thông số 1 chỗ
