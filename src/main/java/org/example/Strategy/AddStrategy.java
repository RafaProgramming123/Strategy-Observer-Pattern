package org.example.Strategy;

public class AddStrategy implements Strategy{

    private final double constant;

    public AddStrategy(double constant) {
        this.constant = constant;
    }

    @Override
    public double apply(double value) {
        return value + constant;
    }
}
