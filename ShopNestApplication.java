package com.shopnest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ShopNestApplication {
    public static void main(String[] args) {
        SpringApplication.run(ShopNestApplication.class, args);
        System.out.println("✅ ShopNest Backend is running at http://localhost:8080");
    }
}
