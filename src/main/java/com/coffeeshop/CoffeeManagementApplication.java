package com.coffeeshop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point of the application. Running main() starts an embedded web server
 * (Tomcat) and scans this package and its sub-packages for controllers and services.
 */
@SpringBootApplication
public class CoffeeManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(CoffeeManagementApplication.class, args);
    }
}
