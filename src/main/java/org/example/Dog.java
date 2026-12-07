package org.example;

public class Dog extends Animals {
    private String breed;

    public Dog(String name, int age) {
        super(name, age);
    }

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    public void makeSound() {
        System.out.println("Woof!");
    }

    public void fetch() {
        System.out.println(getName() + " приносит палку");
    }
}
