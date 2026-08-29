package com.example.java_tryouts.sealed_classes;

public sealed class Car extends Vehicle permits EV {
    public Car(Long registrationNumber, String color) {
        super(registrationNumber, color, 4);
    }
}
