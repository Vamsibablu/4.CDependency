package com.example.CDependency.CircularDependency;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PayementService {
    // constructor injection start
    // private OrderService orderService;
    // Error because of circular reference in constructor injection so use field or setter injection
    //    PayementService(OrderService orderService){
    //        this.orderService=orderService;
    //    }
    // Constructor injection end

    // Setter Injection Start
    //    private OrderService orderService;
    //    @Autowired
    //    public void setOrderService(OrderService orderService) {
    //        this.orderService = orderService;
    //    }
    // Setter Injection End

    // Field Injection Start
    @Autowired
    private OrderService orderService;
    // Field Injection End

    void payementMethod1(){
        System.out.println("payement method 1");
        orderService.orderMethod2();
    }

}
