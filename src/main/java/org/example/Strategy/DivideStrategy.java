package org.example.Strategy;

public class DivideStrategy implements Strategy{


    private final double constant;

    public DivideStrategy(double constant) {
        this.constant = constant;
    }

    @Override
    public double apply(double value) {
        return value / constant;
    }
}
