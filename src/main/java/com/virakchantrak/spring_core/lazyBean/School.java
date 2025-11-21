package com.virakchantrak.spring_core.lazyBean;

import org.springframework.stereotype.Component;

@Component
public class School {

    public School() {
        System.out.println("School bean created!");
    }
}
