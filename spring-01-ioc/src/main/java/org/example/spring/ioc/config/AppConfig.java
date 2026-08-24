package org.example.spring.ioc.config;

import org.example.spring.ioc.bean.Car;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration // 告诉Spring容器，这是一个配置类
//@Import(Car.class)
//@Import(FileInfo.class)
//@ComponentScan("org.example.spring.ioc")
public class AppConfig {
}
