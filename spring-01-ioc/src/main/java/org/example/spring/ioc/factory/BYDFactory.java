package org.example.spring.ioc.factory;

import org.example.spring.ioc.bean.Car;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.FactoryBean;
import org.springframework.stereotype.Component;

@Component
public class BYDFactory implements FactoryBean<Car> {
    /**
     * 是单例吗
     * true：是单例
     * false：不是单例
     * @return
     */
    @Override
    public boolean isSingleton() {
        return true;
    }

    /**
     * 调用此方法给容器创建对象
     * @return
     * @throws Exception
     */
    @Override
    public Car getObject() throws Exception {
        Car car = new Car();
        return car;
    }

    /**
     * 说明造的东西类型
     * @return
     */
    @Override
    public @Nullable Class<?> getObjectType() {
        return null;
    }
}
