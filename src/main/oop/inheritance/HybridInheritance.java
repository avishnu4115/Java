package main.oop.inheritance;

import main.objects.Animal;
import main.interfaces.Flyable;
import main.interfaces.Swimmable;

public class HybridInheritance extends Animal implements Flyable, Swimmable {
    @Override
    public void fly() {
        System.out.println("This animal can fly.");
    }

    @Override
    public void swim() {
        System.out.println("This animal can swim.");
    }

    public static void main(String[] args) {
        HybridInheritance example = new HybridInheritance();
        example.eat();
        example.fly();
        example.swim();
    }
}