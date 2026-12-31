package org.example;

public class Main2 {
    public static void main(String[] args) {
        Cat cat1 = new Cat("Cat1", 1);
        Cat cat2 = new Cat("Cat2", 3, true);

        Dog dog1 = new Dog("Dog1", 2, "Wolf");
        Dog dog2 = new Dog("Dog2", 4);


        cat1.printInfo();
        cat1.makeSound();

        cat2.printInfo();
        cat2.makeSound();

        dog1.printInfo();
        dog1.makeSound();

        dog2.printInfo();
        dog2.makeSound();

        Animals[] animals = {cat1, cat2, dog1, dog2};

        for (Animals animal : animals) {
            animal.makeSound();
            animal.printInfo();
        }
    }
}
