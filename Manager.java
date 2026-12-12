public class Manager extends User {

    public Manager(int userId, String name) {
        super(userId, name);
    }

    @Override
    public void login() {
        System.out.println(getName() + " logged in as Manager.");
    }

    public void manageBookings() {
        System.out.println("Manager is managing hotel bookings.");
    }
}