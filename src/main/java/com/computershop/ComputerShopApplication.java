package com.computershop;

import com.computershop.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.retry.annotation.EnableRetry;

@Slf4j
@SpringBootApplication
@EnableRetry
@RequiredArgsConstructor
public class ComputerShopApplication implements CommandLineRunner {

    private final AuthService authService;

    public static void main(String[] args) {
        SpringApplication.run(ComputerShopApplication.class, args);
    }

    @Override
    public void run(String... args) {
        // authService.createDefaultAdmin();  // закомментировать
        log.info("Application started");
    }
}