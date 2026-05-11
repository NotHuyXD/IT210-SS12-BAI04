package com.hospital.bai1.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class HospitalInfoRunner implements CommandLineRunner {

    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hotline;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=========================================");
        System.out.println("       THÔNG TIN HỆ THỐNG BỆNH VIỆN      ");
        System.out.println("=========================================");
        System.out.println("Tên bệnh viện : " + hospitalName);
        System.out.println("Hotline liên hệ: " + hotline);
        System.out.println("=========================================");
    }
}