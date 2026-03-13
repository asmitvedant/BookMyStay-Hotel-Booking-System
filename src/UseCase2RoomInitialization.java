public class UseCase2RoomInitialization {

    public static void main(String[] args) {

        System.out.println("=== Use Case 2: Room Initialization ===");

        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        single.displayRoomDetails();
        doubleRoom.displayRoomDetails();
        suite.displayRoomDetails();
    }
}