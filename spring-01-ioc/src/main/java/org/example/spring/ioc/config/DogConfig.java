package org.example.spring.ioc.config;

import org.example.spring.ioc.bean.Dog;
import org.example.spring.ioc.controller.UserController;
import org.example.spring.ioc.bean.Person;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnResource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

@Configuration

public class DogConfig {
//    @ConditionalOnMissingBean(value = UserController.class)
    @Lazy
    @Bean("hle")
    public Dog lck(){
        return new Dog();
    }

    @ConditionalOnResource(resources = {"classpath:dog.txt"})
    @Bean("dog1")
    public Dog dog1(){
        return new Dog();
    }
}
