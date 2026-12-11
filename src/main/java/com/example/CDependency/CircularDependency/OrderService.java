package com.example.CDependency.CircularDependency;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    // Constructor Injection Start
    // private PayementService payementService;
    // Error because of circular reference in constructor injection
    //    OrderService(PayementService payementService){
    //        this.payementService = payementService;
    //    }
    // Constructor Injection End

    // Setter Injection Start
    //    private PayementService payementService;
    //    @Autowired
    //    public void setPayementService(PayementService payementService) {
    //        this.payementService = payementService;
    //    }
    // Setter Injection End


    // Field Injection Start
    @Autowired
    private PayementService payementService;
    // Field Injection End

    public void orderMethod1(){
        System.out.println("order placed method 1");
        payementService.payementMethod1();
    }

    void orderMethod2(){
        System.out.println("order places method 2");
    }
}
