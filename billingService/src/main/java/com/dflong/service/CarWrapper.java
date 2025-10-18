package com.dflong.service;

import com.dflong.Car;
import com.dflong.Person;

public class CarWrapper implements Car {

    private Car car;

    public CarWrapper(Car car) {
        this.car = car;
    }

    @Override
    public String color() {
        return "wrapper car";
    }

    @Override
    public void setPerson(Person person) {
        System.out.println("setPerson");
    }

    @Override
    public Person getPerson() {
        return null;
    }
}
