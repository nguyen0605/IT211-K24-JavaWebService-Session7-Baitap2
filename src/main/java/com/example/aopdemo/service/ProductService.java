package com.example.aopdemo.service;

import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public String addProduct(String productName) {
        System.out.println("SERVICE: Da them san pham " + productName);
        return "Them san pham thanh cong";
    }
}
