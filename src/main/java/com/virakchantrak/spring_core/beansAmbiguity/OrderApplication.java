package com.virakchantrak.spring_core.beansAmbiguity;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class OrderApplication {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(OrderConfig.class);
        OrderClient orderClient = context.getBean(OrderClient.class);
        orderClient.displayOrder();
    }
}
