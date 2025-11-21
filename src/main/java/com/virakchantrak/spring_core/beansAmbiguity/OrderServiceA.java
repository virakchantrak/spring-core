package com.virakchantrak.spring_core.beansAmbiguity;

import org.springframework.stereotype.Component;

@Component
public class OrderServiceA implements OrderService{
    @Override
    public String order() {
        return "OrderClient form service A";
    }
}
