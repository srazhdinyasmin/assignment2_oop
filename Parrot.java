package com.example.zoo;

public class Parrot extends Animal {
    public Parrot(String id, String name, int age) {
        super(id, name, age);
    }

    @Override
    public String makeSound() {
        return "Chirp";
    }
}
