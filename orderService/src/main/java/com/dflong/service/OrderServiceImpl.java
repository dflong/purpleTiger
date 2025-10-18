package com.dflong.service;

import com.dflong.OrderService;
import org.apache.dubbo.config.annotation.Service;
import org.springframework.stereotype.Component;

@Service
@Component("orderService")
public class OrderServiceImpl implements OrderService {
    @Override
    public String getContractNo() {
        return "MC子龙";
    }
}
