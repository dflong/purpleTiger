package com.dflong;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.beans.BeansException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.core.env.Environment;

@SpringBootApplication
@EnableDubbo
public class BillingApplication implements ApplicationContextAware {

    // D:\Java\apache-zookeeper-3.9.4-bin\bin\ 启动zookeeper
    public static void main(String[] args) {
        SpringApplication.run(BillingApplication.class,args);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        // 获取application.properties配置
        Environment environment = applicationContext.getEnvironment();
        String property = environment.getProperty("dubbo.application.name");
        System.out.println(property);
    }
}
