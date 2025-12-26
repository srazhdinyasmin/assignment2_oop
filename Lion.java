package com.example.zoo;

public class Lion extends Animal {
    public Lion(String id, String name, int age) {
        super(id, name, age);
    }

    @Override
    public String makeSound() {
        return "Roar";
    }
}
