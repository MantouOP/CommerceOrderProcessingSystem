public class Product {
    private String productName;
    private double price;
    private int stockQuantity;

    public Product(String productName, double price, int stockQuantity) {
        this.productName = productName;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public boolean reduceStock(int amount) {
        if (amount <= stockQuantity) {
            stockQuantity -= amount;
            return true;
        }
        return false;
    }
}
