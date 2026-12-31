package org.example;

public class Animals {
    private String name;
    private int age;

    public Animals(String name, int age) {
        this.name = name;
        setAge(age);
    }


    public void makeSound() {
        System.out.println("Some sound");
    }

    public void printInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        this.age = age;
    }
}
