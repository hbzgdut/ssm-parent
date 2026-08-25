package org.example.spring.ioc.config;

import org.example.spring.ioc.bean.Person;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration//告诉Spring容器，这是一个配置lei
/**
 * 导入第三方
 *
 */

/**
 * @Scope 调整作用域
 * @Scope("prototype"): 多实例，每次获取都是新的对象
 * @Scope("singleton"): 单实例，默认值，容器启动时创建对象
 * @lazy : 延迟加载，容器启动时不创建对象，什么时候获取 什么时候创建
 * @Scope("request"): 每次请求创建一个对象
 * @Scope("session"): 每次会话创建一个对象
 */


public class PersonConfig {

    @Bean("bill")
    public Person bill(){
        Person person = new Person();
        person.setName("bill");
        person.setAge(23);
        person.setGender("man");
        return person;
    }


//    @Scope("prototype")
    @Bean("blg")//这里也可以取名
    public Person hbz(){
        Person person = new Person();
        person.setName("hbz");
        person.setAge(23);
        person.setGender("man");
        return person;
    }

    @Bean("tes")
    public Person tes(){
        Person person = new Person();
        person.setName("zbh");
        person.setAge(23);
        person.setGender("man");
        return person;
    }


}
