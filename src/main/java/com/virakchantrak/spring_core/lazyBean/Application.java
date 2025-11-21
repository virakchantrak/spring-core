package com.virakchantrak.spring_core.lazyBean;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {
    public static void main(String[] args) {
        System.out.println("=== Starting Spring Context ===");
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(BeanConfig.class);

        System.out.println("=== Spring Context Started ===");

        // Now we request LazyStudent
        LazyStudent student = context.getBean(LazyStudent.class);
        student.study();

        context.close();
    }
}
