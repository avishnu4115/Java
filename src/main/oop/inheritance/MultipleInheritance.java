package main.oop.inheritance;

import main.interfaces.Flyable;
import main.interfaces.Swimmable;

public class MultipleInheritance implements Flyable, Swimmable {
    @Override
    public void fly() {
        System.out.println("This class can fly.");
    }

    @Override
    public void swim() {
        System.out.println("This class can swim.");
    }

    public static void main(String[] args) {
        MultipleInheritance example = new MultipleInheritance();
        example.fly();
        example.swim();
    }
}