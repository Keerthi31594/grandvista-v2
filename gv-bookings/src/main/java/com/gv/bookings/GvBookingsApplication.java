package com.gv.bookings;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class GvBookingsApplication {
    public static void main(String[] args) {
        SpringApplication.run(GvBookingsApplication.class, args);
    }
}