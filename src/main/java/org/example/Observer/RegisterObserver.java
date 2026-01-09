package org.example.Observer;

import org.example.Strategy.Strategy;

public class RegisterObserver implements Observer {

    private final Strategy strategy;

    public RegisterObserver(Register register, Strategy strategy) {
        this.strategy = strategy;
        register.addObserver(this);
    }

    @Override
    public void update(double newValue) {
        double result = strategy.apply(newValue);
        System.out.println("Result: " + result);
    }
}