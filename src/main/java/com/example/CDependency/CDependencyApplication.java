package com.example.CDependency;

import com.example.CDependency.CircularDependency.OrderService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class CDependencyApplication {

	public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Circular Dependency
        OrderService orderService = context.getBean(OrderService.class);
        orderService.orderMethod1();
	}

}
