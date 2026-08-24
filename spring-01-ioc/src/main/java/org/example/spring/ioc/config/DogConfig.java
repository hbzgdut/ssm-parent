package org.example.spring.ioc.config;

import org.example.spring.ioc.bean.Dog;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

@Configuration

public class DogConfig {
    @Lazy
    @Bean("hle")
    public Dog lck(){
        return new Dog();
    }
}
