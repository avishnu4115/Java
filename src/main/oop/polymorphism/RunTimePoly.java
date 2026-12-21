package main.oop.polymorphism;

import main.objects.Animal;
import main.objects.Cat;
import main.objects.Dog;

/**
 * Polymorphism means one name can have different forms.
 * Runtime polymorphism happens when Java chooses which overridden method to
 * run while the program is running, based on the object's actual type.
 * This is called dynamic method dispatch: an {@code Animal} reference can call
 * the {@code Dog} or {@code Cat} method that matches the actual object.
 * Upcasting means storing a child-class object in a parent-class reference.
 * Here, a {@code Dog} or {@code Cat} object is upcast to an {@code Animal} reference.
 */
public class RunTimePoly {

    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.makeSound(); // The object is an Animal, so Animal.makeSound() runs.

        Animal dog = new Dog(); // Upcasting: a Dog object is stored in an Animal reference.
        dog.makeSound(); // The object is a Dog, so the overridden Dog.makeSound() runs.

        Animal cat = new Cat(); // Upcasting: a Cat object is stored in an Animal reference.
        cat.makeSound(); // The object is a Cat, so the overridden Cat.makeSound() runs.
    }
}
