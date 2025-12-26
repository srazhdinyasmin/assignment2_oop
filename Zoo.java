package com.example.zoo;

import java.util.ArrayList;
import java.util.Comparator;

public class Zoo {
    private ArrayList<Animal> animals = new ArrayList<>();

    // add to data pool
    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    // searching
    public Animal findById(String id) {
        for (Animal a : animals) {
            if (a.getId().equals(id)) {
                return a;
            }
        }
        return null;
    }

    // filtering (по минимальному возрасту)
    public ArrayList<Animal> filterByMinAge(int minAge) {
        ArrayList<Animal> result = new ArrayList<>();
        for (Animal a : animals) {
            if (a.getAge() >= minAge) {
                result.add(a);
            }
        }
        return result;
    }

    // sorting (по имени)
    public void sortByName() {
        animals.sort(Comparator.comparing(Animal::getName, String.CASE_INSENSITIVE_ORDER));
    }

    // вывод всех (полиморфизм: makeSound() разный у разных животных)
    public void printAll() {
        for (Animal a : animals) {
            System.out.println(a + ", sound=" + a.makeSound());
        }
    }
}
