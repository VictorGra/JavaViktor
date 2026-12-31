package org.example;

public class Cat extends Animals {
    private boolean isIndoor;

    public Cat(String name, int age) {
        super(name, age);
    }

    public Cat(String name, int age, boolean isIndoor) {
        super(name, age);
        this.isIndoor = isIndoor;
    }

    public void makeSound() {
        System.out.println("Meow!");
    }

}
