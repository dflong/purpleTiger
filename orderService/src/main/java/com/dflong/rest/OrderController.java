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

import java.math.BigDecimal;

@RestController
public class OrderController implements ApplicationContextAware {

    @Autowired
    OrderService orderService;

    @Reference(loadbalance = "roundrobin")
    private BillingService billingService;

    ApplicationContext applicationContext;

    @GetMapping("/api")
    public String getRealAmount() {
        BigDecimal realAmount = billingService.getRealAmount(new BigDecimal("200.00"), new BigDecimal("99.99"));
        return "realAmount is " + realAmount.toString();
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
