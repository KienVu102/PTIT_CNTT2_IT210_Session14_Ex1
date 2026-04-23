package com.example.session14_ex1;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Session14Ex1Application {

    public static void main(String[] args) {
        SpringApplication.run(Session14Ex1Application.class, args);
    }

    @Bean
    public CommandLineRunner runTest(PaymentService paymentService) {
        return args -> {
            System.out.println("============= BẮT ĐẦU CHẠY THỬ NGHIỆP VỤ =============");

            paymentService.processPayment(1L, 1L, 500.0);

            System.out.println("============= KẾT THÚC CHẠY THỬ NGHIỆP VỤ =============");
        };
    }
}