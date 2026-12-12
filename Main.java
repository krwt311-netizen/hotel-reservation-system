public class Main {

    public static void main(String[] args) {

        // 1. Creating Rooms
        Room room1 = new Room();
        room1.setRoomNumber(101);
        room1.setRoomType("Standard");
        room1.setPrice(1500);

        Room room2 = new Room(102);
        room2.setRoomType("Deluxe");
        room2.setPrice(2500);

        Room room3 = new Room(103, "Deluxe", 2500);

        Room room4 = new Room(104, "Premium", 4000);

        System.out.println("\n===== ROOM DETAILS =====");

        System.out.println(room1);
        System.out.println(room2);
        System.out.println(room3);
        System.out.println(room4);

        Room.displayTotalRooms();


        // 2. Inheritance and Runtime Polymorphism
        System.out.println("\n===== USER LOGIN =====");

        User admin = new Admin(1, "Rahul");
        User manager = new Manager(2, "Amit");
        User customerUser = new Customer(3, "Priya");

        admin.login();
        manager.login();
        customerUser.login();


        // 3. Customer Object
        Customer customer = new Customer(3, "Priya");

        customer.bookRoom();


        // 4. Abstraction and Aggregation
        System.out.println("\n===== ONLINE BOOKING =====");

        Booking onlineBooking =
                new OnlineBooking(501, customer, room3);

        onlineBooking.confirmBooking();
        onlineBooking.showBookingDetails();


        System.out.println("\n===== WALK-IN BOOKING =====");

        Booking walkInBooking =
                new WalkInBooking(502, customer, room4);

        walkInBooking.confirmBooking();
        walkInBooking.showBookingDetails();


        // 5. Interface and Payment
        System.out.println("\n===== PAYMENT =====");

        Payment payment = new UpiPayment();

        payment.pay();


        // 6. equals() and hashCode()
        System.out.println("\n===== ROOM COMPARISON =====");

        Room anotherRoom = new Room(103, "Deluxe", 3000);

        System.out.println("Are rooms equal? " +
                room3.equals(anotherRoom));

        System.out.println("Room 3 hashCode: " +
                room3.hashCode());

        System.out.println("Another Room hashCode: " +
                anotherRoom.hashCode());
    }
}