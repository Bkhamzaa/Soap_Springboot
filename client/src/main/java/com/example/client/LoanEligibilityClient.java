package com.example.client;

import org.springframework.stereotype.Component;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import com.example.soap.client.CustomerRequest;
import com.example.soap.client.Acknowledgement;

@Component
public class LoanEligibilityClient extends WebServiceGatewaySupport {

    public LoanEligibilityClient() {
        // Configure JAXB marshaller
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setContextPath("com.example.soap.client"); // package of generated classes

        try {
            marshaller.afterPropertiesSet();
        } catch (Exception e) {
            throw new RuntimeException("Failed to configure JAXB marshaller", e);
        }

        setMarshaller(marshaller);
        setUnmarshaller(marshaller);
    }

    public Acknowledgement getLoanStatus(CustomerRequest request) {
        return (Acknowledgement) getWebServiceTemplate()
                .marshalSendAndReceive("http://localhost:8080/ws", request);
    }
}
