package com.dflong.rest;

import com.dflong.BillingService;
import com.dflong.OrderService;
import org.apache.dubbo.config.annotation.Reference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BillingController {

    @Reference
    private OrderService orderService;

    @Autowired
    private OrderService orderService1;

    @Reference
    private BillingService billingService;

    @Autowired
    private BillingService billingService1;

    @GetMapping("/api")
    public String getContractNo() {
        return "contractNo is " + orderService.getContractNo();
    }
}
