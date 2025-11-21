package com.virakchantrak.spring_core.lazyBean;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class LazyStudent {
    public LazyStudent() {
        System.out.println("LazyStudent bean created!");
    }

    public void study() {
        System.out.println("LazyStudent is studying!");
    }
}
