package com.example.zoo;

import java.util.Objects;

public abstract class Animal {
    private String id;
    private String name;
    private int age;

    public Animal(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // Abstraction: каждый вид делает звук по-своему
    public abstract String makeSound();

    // Encapsulation: getters/setters
    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + "{id='" + id + "', name='" + name + "', age=" + age + "}";
    }

    // equals/hashCode по id (уникальность животного)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Animal)) return false;
        Animal animal = (Animal) o;
        return Objects.equals(id, animal.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
