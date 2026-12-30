public class Product {
    final int id, price;
    final String name, description;
    final Category category;
    int stock;
    Product(int id, String name, String description, Category category, int price, int stock) {
        this.id = id; this.name = name; this.description = description;
        this.category = category; this.price = price; this.stock = stock;
    }
    public String toString() {
        return id + ". " + name + " [" + category.name() + "] Rs." + price + " (stock " + stock + ")";
    }
}
