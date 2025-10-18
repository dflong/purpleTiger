package com.dflong.service;

import com.dflong.Car;
import com.dflong.Person;

public class RedCar implements Car {
    @Override
    public String color() {
        return "red";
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
