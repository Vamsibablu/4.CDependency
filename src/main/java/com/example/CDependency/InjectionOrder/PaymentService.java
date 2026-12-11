package com.example.CDependency.InjectionOrder;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    private final CustomerService customerService;

    @Autowired
    private FraudService fraudService;

    private NotificationService notificationService;

    // 1. Constructor Injection
    public PaymentService(CustomerService customerService){
        System.out.println("1. Constructor Called");
        this.customerService = customerService;
        System.out.println("Object gets created");
    }

    // 2. Setter Injection
    @Autowired
    public void setNotificationService(NotificationService notificationService){
        System.out.println("3. Setter injection");
    }

    @PostConstruct
    public void init(){
        System.out.println("4. Post Construct");
    }
}

