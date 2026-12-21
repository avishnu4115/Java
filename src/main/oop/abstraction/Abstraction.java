package main.oop.abstraction;

/**
 * Abstraction means showing what an object can do while hiding how it does it.
 * An abstract class describes the common actions of its child classes without
 * needing to provide every action's implementation.
 */
public class Abstraction {

    public static void main(String[] args) {
        Vehicle car = new Car();
        car.start(); // Car provides the implementation of the abstract method.
        car.stop(); // Car uses the concrete method inherited from Vehicle.
    }
}

/**
 * An abstract class cannot be created directly. It can declare abstract
 * methods, which child classes must implement, and regular methods with bodies.
 */
abstract class Vehicle {
    public abstract void start();

    public void stop() {
        System.out.println("Vehicle stopped.");
    }
}

/** Car is a concrete class, so it provides the missing start() implementation. */
class Car extends Vehicle {
    @Override
    public void start() {
        System.out.println("Car engine started.");
    }
}