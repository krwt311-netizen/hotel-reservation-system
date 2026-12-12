public class Admin extends User {

    public Admin(int userId, String name) {
        super(userId, name);
    }

    @Override
    public void login() {
        System.out.println(getName() + " logged in as Admin.");
    }

    public void manageRooms() {
        System.out.println("Admin is managing hotel rooms.");
    }
}