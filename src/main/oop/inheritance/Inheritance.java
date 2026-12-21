package main.oop.inheritance;

import main.humans.Child;
import main.humans.Parent;
import main.objects.Cat;
import main.objects.Dog;

public class Inheritance {
    public static void main(String[] args) {

        //hierarcial Inheritance consider both cat and dog
        //Single level Inheritance for dog
        Dog dog = new Dog();
        dog.setAge(String.valueOf(5));
        dog.setName("Bunty");
        dog.eat();
        dog.makeSound();//method overrides here

        Cat cat = new Cat();
        cat.setAge("3");
        cat.setName("chimki");

        //Multi Level Inheritence for child ,parent grandparent
        Child child = new Child();
        child.setAge(8);
        child.setName("ranm");

        Parent parent = new Parent();
        parent.setAge(54);
        parent.setName("boom bam");
    }
}
