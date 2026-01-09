package org.example;

import org.example.Observer.Register;
import org.example.Observer.RegisterObserver;
import org.example.Strategy.AddStrategy;
import org.example.Strategy.DivideStrategy;
import org.example.Strategy.MultiplyStrategy;
import org.example.Strategy.SubtractStrategy;

public class Main {

    public static void main(String[] args) {

        Register register = new Register();

        System.out.println("Adding observers...");
        RegisterObserver obs1 =
                new RegisterObserver(register, new AddStrategy(5));
        RegisterObserver obs2 =
                new RegisterObserver(register, new DivideStrategy(2));

        System.out.println("\nSetting register value to 10");
        register.setValue(10);

        System.out.println("\nAdding another observer...");
        RegisterObserver obs3 =
                new RegisterObserver(register, new MultiplyStrategy(3));

        System.out.println("\nSetting register value to 4");
        register.setValue(4);

        System.out.println("\nRemoving one observer...");
        register.removeObserver(obs2);

        System.out.println("\nSetting register value to 6");
        register.setValue(6);

        System.out.println("\nAdding subtraction observer...");
        RegisterObserver obs4 =
                new RegisterObserver(register, new SubtractStrategy(1.5));

        System.out.println("\nSetting register value to 8");
        register.setValue(8);
    }
}
