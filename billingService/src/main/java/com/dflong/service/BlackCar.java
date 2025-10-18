package com.dflong.service;

import com.dflong.Car;
import com.dflong.Person;

public class BlackCar implements Car {
    @Override
    public String color() {
        return "black";
    }

    @Override
    public void setPerson(Person person) {
        this.person = person;
    }

    @Override
    public Person getPerson() {
        return person;
    }

    Person person;
}
