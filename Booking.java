public abstract class Booking {

    private int bookingId;
    private Customer customer;
    private Room room;

    // Constructor
    public Booking(int bookingId, Customer customer, Room room) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
    }

    // Abstract method
    public abstract void confirmBooking();

    // Normal method
    public void showBookingDetails() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Room Details: " + room);
    }

    public int getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Room getRoom() {
        return room;
    }
}