package com.dflong;

import org.apache.dubbo.common.URL;
import org.apache.dubbo.common.extension.ExtensionLoader;
import org.apache.dubbo.rpc.Protocol;

import java.util.ServiceLoader;

public class SPI {

    public static void main(String[] args) {
        // Java SPI机制 问题：会加载所有实现类
//        ServiceLoader<Car> cars = ServiceLoader.load(Car.class);
//        for (Car car : cars) {
//            System.out.println(car.color());
//        }

        // Dubbo SPI 按需加载
        ExtensionLoader<Car> extensionLoader = ExtensionLoader.getExtensionLoader(Car.class);
        Car car = extensionLoader.getExtension("black");
        URL url = new URL("dubbo", "127.0.0.1", 8080);
        url = url.addParameter("person", "girl");
        Person person = car.getPerson();
        String name = person.getName(url);
        System.out.println(name);
    }
}
