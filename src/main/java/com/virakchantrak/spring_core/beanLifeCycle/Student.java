package com.virakchantrak.spring_core.beanLifeCycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class Student implements InitializingBean, DisposableBean {
    private String name;

    public Student() {
        System.out.println("1️⃣ [Constructor] Student object created");
        this.name = "Virak";
    }

    @PostConstruct
    public void postConstruct() {
        System.out.println("2️⃣ [@PostConstruct] Student initialized: " + name);
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("3️⃣ [InitializingBean] afterPropertiesSet called");
    }

    public void customInit() {
        System.out.println("4️⃣ [Custom Init] Setting up Student resources");
    }

    @PreDestroy
    public void preDestroy() {
        System.out.println("5️⃣ [@PreDestroy] Student is about to be destroyed");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("6️⃣ [DisposableBean] destroy() called");
    }

    public void customDestroy() {
        System.out.println("7️⃣ [Custom Destroy] Cleaning up Student resources");
    }

    public void study() {
        System.out.println("📚 Student " + name + " is studying!");
    }

}
