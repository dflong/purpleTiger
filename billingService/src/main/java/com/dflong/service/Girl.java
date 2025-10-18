package com.dflong.service;

import com.dflong.Person;
import org.apache.dubbo.common.URL;
import org.apache.dubbo.common.extension.Adaptive;

public class Girl implements Person {

    @Override
    public String getName(URL url) {
        return "xxxxx";
    }
}
