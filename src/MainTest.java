public class MainTest {
    public static void main(String[] args) {

        Customer c1 = new Customer("Emmanuel", true, "emmanuel@gmail.com");

        System.out.println("====== Customer Information ======");
        System.out.println("Name: " + c1.getName());
        System.out.println("Email: " + c1.getEmail());
        System.out.println("VIP Status: " + (c1.isVIP() ? "Yes" : "No"));
        System.out.println("==================================\n");

        Product p1 = new Product("Keyboard", 120, 5);
        Product p2 = new Product("Mouse", 60, 2);

        Order order = new Order(c1);

        order.addProduct(p1, 2);
        order.addProduct(p2, 1);

        double finalAmount = order.calculateTotal();
        System.out.println("Final Amount: RM " + finalAmount);

        Payment payment = new CreditCardPayment(finalAmount, "1234-5678-9999");
        payment.processPayment();
    }
}
