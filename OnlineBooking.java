public class OnlineBooking extends Booking {

    public OnlineBooking(int bookingId, Customer customer, Room room) {
        super(bookingId, customer, room);
    }

    @Override
    public void confirmBooking() {
        System.out.println("Online booking confirmed successfully.");
    }
}