package com.virakchantrak.spring_core.beansAmbiguity;

import org.springframework.stereotype.Component;

@Component
public class OrderServiceB implements OrderService{
    @Override
    public String order() {
        return "OrderClient from service B";
    }
}
