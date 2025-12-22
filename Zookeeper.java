public class Zookeeper {

    private String name;
    private int experience;

    public Zookeeper(String name, int experience) {
        this.name = name;
        this.experience = experience;
    }

    public int getExperience() {
        return experience;
    }

    public void printInfo() {
        System.out.println("Zookeeper: " + name + ", experience: " + experience + " years");
    }
}
