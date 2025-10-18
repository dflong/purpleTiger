package com.dflong;

import org.apache.dubbo.common.extension.SPI;

@SPI
public interface Car {

    String color();

    void setPerson(Person person);

    Person getPerson();
}
