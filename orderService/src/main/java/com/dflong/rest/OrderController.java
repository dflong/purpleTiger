package com.dflong.rest;

import com.dflong.BillingService;
import com.dflong.OrderService;
import org.apache.dubbo.config.annotation.Reference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class OrderController {

    @Autowired
    OrderService orderService;

    @Reference(loadbalance = "roundrobin")
    private BillingService billingService;

    @GetMapping("/api")
    public String getRealAmount() {
        BigDecimal realAmount = billingService.getRealAmount(new BigDecimal("200.00"), new BigDecimal("99.99"));
        return "realAmount is " + realAmount.toString();
    }
}
