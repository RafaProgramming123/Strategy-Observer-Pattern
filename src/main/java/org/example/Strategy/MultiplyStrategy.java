package org.example.Strategy;

public class MultiplyStrategy implements Strategy{
   private final double constant;

    public MultiplyStrategy(double constant) {
        this.constant = constant;
    }

    @Override
    public double apply(double value) {
        return value * constant;
    }
}
