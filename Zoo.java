public class Zoo {

    private String zooName;
    private boolean open;

    public Zoo(String zooName, boolean open) {
        this.zooName = zooName;
        this.open = open;
    }

    public boolean isOpen() {
        return open;
    }

    public void printInfo() {
        System.out.println("Zoo name: " + zooName + ", open: " + open);
    }
}
