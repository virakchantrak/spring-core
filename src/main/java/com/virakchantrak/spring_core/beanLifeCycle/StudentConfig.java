package com.virakchantrak.spring_core.beanLifeCycle;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StudentConfig {

    @Bean(initMethod = "customInit", destroyMethod = "customDestroy")
    public Student student() {
        return new Student();
    }
}

