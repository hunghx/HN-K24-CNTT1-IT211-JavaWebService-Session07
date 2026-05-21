package com.bank.digital.transaction;

import com.bank.digital.transaction.service.TransactionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Demo1Application {

    public static void main(String[] args) {
        SpringApplication.run(Demo1Application.class, args);
    }
    @Bean
    public CommandLineRunner runner(TransactionService service){
        return args -> {
            service.processPayment("09437",1000.0);
        };
    }

}
