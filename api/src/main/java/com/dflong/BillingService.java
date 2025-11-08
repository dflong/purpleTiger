package com.dflong;

import java.math.BigDecimal;

public interface BillingService {

    BigDecimal getRealAmount(BigDecimal totalAmount, BigDecimal reduceAmount);

    String getCurrency();
}
