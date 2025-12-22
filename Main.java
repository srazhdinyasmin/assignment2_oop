public class Main {

    public static void main(String[] args) {

        Animal animal1 = new Animal("Mila", 5);
        Animal animal2 = new Animal("Leo", 10);

        Zookeeper keeper1 = new Zookeeper("John", 2);
        Zookeeper keeper2 = new Zookeeper("Mina", 6);

        Zoo zoo = new Zoo("City Zoo", true);

        // print info
        System.out.println("=== ZOO ===");
        zoo.printInfo();

        System.out.println("\n=== ANIMALS ===");
        animal1.printInfo();
        animal2.printInfo();

        System.out.println("\n=== ZOOKEEPERS ===");
        keeper1.printInfo();
        keeper2.printInfo();

        System.out.println("\n=== ZOO STATUS ===");
        if (zoo.isOpen()) {
            System.out.println("Zoo is open");
        } else {
            System.out.println("Zoo is closed");
        }

        System.out.println("\n=== ANIMAL LIST ===");
        Animal[] animals = { animal1, animal2 };

        for (int i = 0; i < animals.length; i++) {
            animals[i].printInfo();
        }

        System.out.println("\n=== EXPERIENCE COMPARISON ===");
        if (keeper1.getExperience() > keeper2.getExperience()) {
            System.out.println("John is more experienced");
        } else {
            System.out.println("Mina is more experienced");
        }
    }
}
