package com.example.java_tryouts.sealed_classes;

public sealed class Vehicle permits Car {
    Long registrationNumber;
    String color;
    Integer numberOfWheels;

    public Vehicle(Long registrationNumber, String color, Integer numberOfWheels) {
        this.registrationNumber = registrationNumber;
        this.color = color;
        this.numberOfWheels = numberOfWheels;
    }
}
