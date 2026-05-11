package com.hospital.bai1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Chào mừng bạn đến với Hệ thống Quản lý Bệnh viện!";
    }
}