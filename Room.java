import java.util.Objects;

public class Room {

    // Instance variables
    private int roomNumber;
    private String roomType;
    private double price;

    // Static variables
    static String hotelName = "Hilton";
    static int totalRooms;

    // Static block
    static {
        System.out.println("Welcome to " + hotelName + " Hotel");
    }

    // No-argument constructor
    public Room() {
        totalRooms++;
    }

    // Constructor with room number
    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
        totalRooms++;
    }

    // Parameterized constructor
    public Room(int roomNumber, String roomType, double price) {
        this.roomNumber = roomNumber;
        setRoomType(roomType);
        setPrice(price);
        totalRooms++;
    }

    // Getters
    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPrice() {
        return price;
    }

    // Setters with validation
    public void setRoomNumber(int roomNumber) {
        if (roomNumber > 0) {
            this.roomNumber = roomNumber;
        } else {
            System.out.println("Invalid room number");
        }
    }

    public void setRoomType(String roomType) {
        if (roomType != null && !roomType.isEmpty()) {
            this.roomType = roomType;
        } else {
            System.out.println("Invalid room type");
        }
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Invalid price");
        }
    }

    // Static methods
    public static void displayHotelName() {
        System.out.println("Hotel Name: " + hotelName);
    }

    public static void displayTotalRooms() {
        System.out.println("Total Rooms: " + totalRooms);
    }

    // Display room details
    public void displayRoomDetails() {
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Room Type: " + roomType);
        System.out.println("Price: " + price);
    }

    // Phase 2: toString()
    @Override
    public String toString() {
        return "Room Number: " + roomNumber
                + ", Room Type: " + roomType
                + ", Price: " + price;
    }

    // Phase 2: equals()
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Room other = (Room) obj;

        return roomNumber == other.roomNumber
                && Objects.equals(roomType, other.roomType);
    }

    // Phase 2: hashCode()
    @Override
    public int hashCode() {
        return Objects.hash(roomNumber, roomType);
    }
}