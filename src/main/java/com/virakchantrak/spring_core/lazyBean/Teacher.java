package com.virakchantrak.spring_core.lazyBean;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class Teacher {
    private final LazyStudent student;

    public Teacher(@Lazy LazyStudent student) {
        this.student = student;
        System.out.println("Teacher bean created!");
    }

    public void callStudent() {
        student.study();
    }
}
