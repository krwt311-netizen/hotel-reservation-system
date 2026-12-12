public class UpiPayment implements Payment {

    @Override
    public void pay() {
        System.out.println("Payment completed successfully through UPI.");
    }
}