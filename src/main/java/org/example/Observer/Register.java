package org.example.Observer;

import java.util.ArrayList;
import java.util.List;

public class Register implements Subject{

    private double value;
    private final List<Observer> observers = new ArrayList<>();

    public void setValue(double value) {
        this.value = value;
        notifyObservers();
    }

    public double getValue() {
        return value;
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(value);
        }
    }
}
