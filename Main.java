package com.example.zoo;

public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo();

        zoo.addAnimal(new Lion("A1", "Simba", 5));
        zoo.addAnimal(new Parrot("A2", "Kesha", 2));
        zoo.addAnimal(new Lion("A3", "Nala", 4));

        System.out.println("=== All animals ===");
        zoo.printAll();

        System.out.println("\n=== Search by id: A2 ===");
        Animal found = zoo.findById("A2");
        System.out.println(found);

        System.out.println("\n=== Filter: age >= 4 ===");
        for (Animal a : zoo.filterByMinAge(4)) {
            System.out.println(a);
        }

        System.out.println("\n=== Sort by name ===");
        zoo.sortByName();
        zoo.printAll();

        // показать equals/hashCode (уникальность по id)
        System.out.println("\n=== equals/hashCode test ===");
        Animal x = new Lion("A1", "OtherName", 10);
        System.out.println("new Lion(A1) equals Simba? -> " + x.equals(zoo.findById("A1")));
    }
}
