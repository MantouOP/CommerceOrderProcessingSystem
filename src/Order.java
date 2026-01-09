import java.util.ArrayList;

public class Order {
    private Customer customer;
    private ArrayList<Product> productList;
    private double totalAmount;

    public Order(Customer customer) {
        this.customer = customer;
        this.productList = new ArrayList<>();
        this.totalAmount = 0;
    }

    public void addProduct(Product product, int quantity) {
        if (product.getStockQuantity() < quantity) {
            System.out.println("❌ Not enough stock for " + product.getProductName());
            return;
        }

        product.reduceStock(quantity);
        productList.add(product);
        totalAmount += product.getPrice() * quantity;
        System.out.println("✔ Added " + quantity + " x " + product.getProductName());
    }

    public double calculateTotal() {
        if (customer.isVIP()) {
            System.out.println("🎉 VIP Discount 10% Applied");
            return totalAmount * 0.9;
        }
        return totalAmount;
    }

    public Customer getCustomer() {
        return customer;
    }
}
