package com.virakchantrak.spring_core.beanLifeCycle;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class StudentApplication {
    public static void main(String[] args) {
        System.out.println("=== Starting Spring Context ===");
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(StudentConfig.class);

        System.out.println("=== Getting Student Bean ===");
        Student student = context.getBean(Student.class);
        student.study();

        System.out.println("=== Closing Spring Context ===");
        context.close();
    }
}
