public class WalkInBooking extends Booking {

    public WalkInBooking(int bookingId, Customer customer, Room room) {
        super(bookingId, customer, room);
    }

    @Override
    public void confirmBooking() {
        System.out.println("Walk-in booking confirmed at reception.");
    }
}