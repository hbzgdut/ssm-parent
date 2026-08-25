package org.example.spring.ioc;

import org.example.spring.ioc.bean.Car;
import org.example.spring.ioc.bean.Dog;
import org.example.spring.ioc.bean.Person;
import org.example.spring.ioc.dao.UserDao;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.stereotype.Component;

import java.util.Map;

//@Component(basePackages = "org.example.spring.ioc") 组件批量扫描
@SpringBootApplication
public class Spring01IocApplication {

    /**
     * 条件注册
     * @param args
     */
    public static void main(String[] args) {
        ConfigurableApplicationContext ioc = SpringApplication.run(Spring01IocApplication.class, args);
        System.out.println("===================");
        Map<String, Person> beans = ioc.getBeansOfType(Person.class);
        System.out.println("beans"+beans);

        Map<String, Dog> beans1 = ioc.getBeansOfType(Dog.class);
        System.out.println("beans1"+beans1);
//        //拿到环境变量
//        ConfigurableEnvironment environment = ioc.getEnvironment();
//
//        String property = environment.getProperty("OS");
//        System.out.println("property:"+property);

    }
    // FactoryBean在容器中放的组件的类型，是接口中泛型指定的类型，组件的名字是 工厂自己的名字
    public static void test05(String[] args) {
        ConfigurableApplicationContext ioc = SpringApplication.run(Spring01IocApplication.class, args);

        Car bean1 = ioc.getBean(Car.class);
        System.out.println(bean1);
        Car bean2 = ioc.getBean(Car.class);
        System.out.println(bean2);
        System.out.println(bean1 == bean2);

        Map<String, Car> beansOfType = ioc.getBeansOfType(Car.class);
        System.out.println(beansOfType);

    }

    /**
     * @Scope
     * @param args
     */
    public static void test04(String[] args) {

        ConfigurableApplicationContext ioc = SpringApplication.run(Spring01IocApplication.class, args);

        System.out.println("ioc-start");

        Object o1 = ioc.getBean("blg");
        System.out.println(o1);
        Object o2 = ioc.getBean("blg");
        System.out.println(o2);
        System.out.println(o1 == o2);
        System.out.println("=====================");

        Dog bean = ioc.getBean(Dog.class);
        System.out.println("dog"+bean);

    }

    /**
     * 分层注解起作用前提是：组件必须在主程序所在包及其子包结构下
     * Spring为我们提供了快速MVC分层注解
     * 1。@Controller：控制层
     * 2。@Service：服务层
     * 3。@Repository：数据访问层
     * 4。@Component：组件层
     * @param args
     */
    public static void test03(String[] args) {
        ConfigurableApplicationContext ioc = SpringApplication.run(Spring01IocApplication.class, args);

        UserDao bean = ioc.getBean(UserDao.class);
        System.out.println(bean);
    }

    /**
     * 组件：框架的底层配置
     *  配置文件；指定位置
     *  配置类：分类管理组件配置
     * 容器启动过程就会创建组件对象
     * 所有对象都是单例，每次从容器中拿取
     * @param args
     */
    public static void test02(String[] args) {
        ConfigurableApplicationContext ioc = SpringApplication.run(Spring01IocApplication.class, args);
        System.out.println("==============ioc-start=============");

        //2.获取组件
        Dog bean = ioc.getBean(Dog.class);
        System.out.println(bean);

        Dog bean1 = ioc.getBean(Dog.class);
        System.out.println(bean1);
        Dog bean2 = ioc.getBean(Dog.class);
        System.out.println(bean2);

        System.out.println("--------------");
        for (String s : ioc.getBeanDefinitionNames()) {
            System.out.println("name:"+s);
        }
    }
    /**
     * 项目的主入口类
     * @param args
     */
    public static void testA(String[] args) {
        //1.跑起一个Spring的应用；ApplicationContext:Spring应用上下文对象；ioc容器
        ConfigurableApplicationContext ioc = SpringApplication.run(Spring01IocApplication.class, args);
        System.out.println("ioc = "+ioc);

        //2.获取容器中的所有组件
//        String[] names = ioc.getBeanDefinitionNames();
//        for (String s : names) {
//            System.out.println("name:"+s);
//        }

        //4.获取容器组件对象：精确获取某个组件
        //组件的四大特性：（名字，类型）、对象、作用域
        //组件名全局唯一：名重复，只会给容器中放最先声明的哪个

        //小结：
        // 1.组件不存在NoSuchBeanDefinitionException
        // 2.组件不唯一
        // 按照类型要一个 NoUniqueBeanDefinitionException
        // 按名字要一个
        // 多个，返回list集合

        //4.1 按组件名字获取对象
        Person o = (Person)ioc.getBean("blg");
        System.out.println("o = "+o);
//        //4.2 按组件类型获取对象
//        Person bean = ioc.getBean(Person.class);
//        System.out.println("bean = "+bean);
        // 4.3 按组件类型获取这种类型的所有对象
        Map<String, Person> type = ioc.getBeansOfType(Person.class);
        System.out.println("type = "+type);
        //4.4 按类型加名字
        Person tes = ioc.getBean("tes", Person.class);
        System.out.println("tes = "+tes);



    }
    //3.给容器中注册一个自己组件，每个组件都有自己名字，方法名就是组件名
//    @Bean("blg")//这里也可以取名
//    public Person hbz(){
//        Person person = new Person();
//        person.setName("hbz");
//        person.setAge(23);
//        person.setGender("man");
//        return person;
//    }

//    @Bean("hle")
//    public Dog lck(){
//        return new Dog();
//    }

//    @Bean("tes")
//    public Person tes(){
//        Person person = new Person();
//        person.setName("zbh");
//        person.setAge(23);
//        person.setGender("man");
//        return person;
//    }

}
