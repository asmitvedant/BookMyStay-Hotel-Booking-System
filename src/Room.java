public abstract class Room {

    protected String type;
    protected double price;

    public Room(String type, double price) {
        this.type = type;
        this.price = price;
    }

    public void displayRoomDetails() {
        System.out.println("Room Type: " + type + " | Price: " + price);
    }
}