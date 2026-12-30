import java.util.ArrayList;

/** Holds all data in ArrayLists and applies the business rules. */
public class ShopService {
    final ArrayList<Customer> customers = new ArrayList<>();
    final ArrayList<Product> products = new ArrayList<>();
    final ArrayList<Order> orders = new ArrayList<>();
    final ArrayList<Review> reviews = new ArrayList<>();

    ShopService() {
        Category electronics = new Category(1, "Electronics");
        Category books = new Category(2, "Books");
        Category fashion = new Category(3, "Fashion");
        add("Headphones", "Wireless, over-ear", electronics, 1499, 10);
        add("Keyboard", "Mechanical, USB", electronics, 2199, 5);
        add("Java Basics", "Beginner guide to Java", books, 450, 20);
        add("T-Shirt", "Cotton, size M", fashion, 399, 30);
    }
    private void add(String n, String d, Category c, int price, int stock) {
        products.add(new Product(products.size() + 1, n, d, c, price, stock));
    }

    Customer register(String name, String email, String password, String address) {
        if (name.isBlank() || !email.contains("@") || password.isBlank()) return null;
        for (Customer c : customers) if (c.email.equalsIgnoreCase(email)) return null;
        Customer c = new Customer(customers.size() + 1, name, email, password, address);
        customers.add(c);
        return c;
    }
    Customer login(String email, String password) {
        for (Customer c : customers)
            if (c.email.equalsIgnoreCase(email) && c.password.equals(password)) return c;
        return null;
    }
    ArrayList<Product> search(String keyword) {
        String k = keyword.toLowerCase();
        ArrayList<Product> found = new ArrayList<>();
        for (Product p : products)
            if (p.name.toLowerCase().contains(k) || p.category.name().toLowerCase().contains(k)) found.add(p);
        return found;
    }
    Product product(int id) {
        for (Product p : products) if (p.id == id) return p;
        return null;
    }
    /** Returns null if the cart is empty or stock is insufficient. */
    Order placeOrder(Customer c, String method, String address) {
        if (c.cart.items.isEmpty()) return null;
        for (CartItem i : c.cart.items) if (i.quantity > i.product.stock) return null;
        ArrayList<OrderItem> items = new ArrayList<>();
        for (CartItem i : c.cart.items) {
            i.product.stock -= i.quantity;
            items.add(new OrderItem(i.product, i.quantity, i.product.price));
        }
        String status = method.equals("COD") ? "PENDING" : "PAID";
        Order o = new Order(orders.size() + 1, c, items,
                new Payment(method, c.cart.total(), status), new Shipping(address, "PROCESSING"));
        orders.add(o);
        c.cart.items.clear();
        return o;
    }
    boolean hasPurchased(Customer c, Product p) {
        for (Order o : orders)
            if (o.customer() == c)
                for (OrderItem i : o.items()) if (i.product() == p) return true;
        return false;
    }
    boolean addReview(Customer c, Product p, int rating, String comment) {
        if (rating < 1 || rating > 5 || !hasPurchased(c, p)) return false;
        reviews.removeIf(r -> r.customer() == c && r.product() == p);
        reviews.add(new Review(c, p, rating, comment));
        return true;
    }
}
