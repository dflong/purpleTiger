package com.dflong.service;

import com.dflong.BillingService;
import org.apache.dubbo.config.annotation.Service;
import org.apache.dubbo.rpc.RpcContext;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Service(protocol = {"dubbo"})
@Component("billingService")
public class BillingServiceImpl implements BillingService {

    @Override
    public BigDecimal getRealAmount(BigDecimal totalAmount, BigDecimal reduceAmount) {
        RpcContext context = RpcContext.getContext();
        System.out.println("dubbo 请求开始处理 ...");
        return totalAmount.add(reduceAmount);
    }

    @Override
    public String getCurrency() {
        return "";
    }
}
