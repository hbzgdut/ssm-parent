package org.example.spring.ioc;

import org.example.spring.ioc.bean.Person;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Spring01IocApplication {
    /**
     * 项目的主入口类
     * @param args
     */
    public static void main(String[] args) {
        //1.跑起一个Spring的应用；ApplicationContext:Spring应用上下文对象；ioc容器
        ConfigurableApplicationContext ioc = SpringApplication.run(Spring01IocApplication.class, args);
        System.out.println("ioc = "+ioc);

        //2.获取容器中的所有组件
        String[] names = ioc.getBeanDefinitionNames();
        for (String s : names) {
            System.out.println("name:"+s);
        }
    }
    //3.给容器中注册一个自己组件，每个组件都有自己名字，方法名就是组件名
    @Bean
    public Person hbz(){
        Person person = new Person();
        person.setName("hbz");
        person.setAge(23);
        person.setGender("man");
        return person;
    }

}
