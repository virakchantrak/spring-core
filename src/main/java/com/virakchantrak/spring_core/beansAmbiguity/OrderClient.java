package com.virakchantrak.spring_core.beansAmbiguity;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderClient {

    private final OrderService orderService;

    public OrderClient(@Qualifier("orderServiceA") OrderService orderService) {
        this.orderService = orderService;
    }

    public void displayOrder() {
        System.out.println(orderService.order());
    }
}
