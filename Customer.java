public class Customer extends User {

    public Customer(int userId, String name) {
        super(userId, name);
    }

    @Override
    public void login() {
        System.out.println(getName() + " logged in as Customer.");
    }

    public void bookRoom() {
        System.out.println("Customer is booking a room.");
    }
}