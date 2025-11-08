package com.dflong.rest;

import com.dflong.BillingService;
import com.dflong.OrderService;
import org.apache.dubbo.config.annotation.Reference;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BillingController implements ApplicationContextAware {

    @Reference
    private OrderService orderService;

    @Autowired
    private OrderService orderService1;

    @Reference
    private BillingService billingService;

    @Autowired
    private BillingService billingService1;

    ApplicationContext applicationContext;

    @GetMapping("/api")
    public String getContractNo() {
        return "contractNo is " + orderService.getContractNo();
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
        // 获取application.properties配置
        Environment environment = applicationContext.getEnvironment();
        String property = environment.getProperty("dubbo.application.name");
        System.out.println(property);
    }
}
