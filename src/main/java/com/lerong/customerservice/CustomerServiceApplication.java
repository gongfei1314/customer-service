package com.lerong.customerservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Customer Service Application
 * Customer Management Microservice
 *
 * @author Claude Code
 * @version 1.0
 */
@SpringBootApplication
@EnableDiscoveryClient
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
        System.out.println("========================================");
        System.out.println("Customer Service Started Successfully!");
        System.out.println("Service Port: 8083");
        System.out.println("========================================");
    }
}
