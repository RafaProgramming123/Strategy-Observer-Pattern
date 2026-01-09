package org.example.Strategy;

public class SubtractStrategy implements Strategy{

   private final double constant;

    public SubtractStrategy(double constant) {
        this.constant = constant;
    }


    @Override
    public double apply(double value) {
        return value - constant ;
    }
}
