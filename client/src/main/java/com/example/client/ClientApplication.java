package com.example.client;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ClientApplication implements CommandLineRunner {  // <-- implement interface

    private final LoanService loanService;

    public ClientApplication(LoanService loanService) {
        this.loanService = loanService;
    }

    public static void main(String[] args) {
        SpringApplication.run(ClientApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {       // <-- now overrides correctly
        loanService.checkLoan();
    }
}
