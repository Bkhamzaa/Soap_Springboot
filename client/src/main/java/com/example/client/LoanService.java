package com.example.client;

import org.springframework.stereotype.Service;
import com.example.soap.client.CustomerRequest;
import com.example.soap.client.Acknowledgement;

@Service
public class LoanService {

    private final LoanEligibilityClient client;

    public LoanService(LoanEligibilityClient client) {
        this.client = client;
    }

    public void checkLoan() {
        // Create request
        CustomerRequest request = new CustomerRequest();
        request.setCustomerName("John Doe");
        request.setAge(30);
        request.setYearlyIncome(50000L);
        request.setCibilScore(750);
        request.setEmploymentMode("Salaried");

        // Call SOAP service
        Acknowledgement ack = client.getLoanStatus(request);

        // Print response using the correct getters
        System.out.println("Is Eligible: " + ack.isIsEligible());
        System.out.println("Approved Amount: " + ack.getApprovedAmount());

        // Print any criteria mismatches
        if (!ack.getCriteriaMismatch().isEmpty()) {
            System.out.println("Criteria Mismatches:");
            for (String mismatch : ack.getCriteriaMismatch()) {
                System.out.println(" - " + mismatch);
            }
        } else {
            System.out.println("No Criteria Mismatches.");
        }
    }
}
