import java.util.Scanner;

public class Main {
    static final Scanner in = new Scanner(System.in);
    static final ShopService shop = new ShopService();

    static String ask(String label) {
        System.out.print(label + ": ");
        if (!in.hasNextLine()) System.exit(0);
        return in.nextLine().trim();
    }
    static int number(String label) {
        while (true) {
            try { return Integer.parseInt(ask(label)); }
            catch (NumberFormatException e) { System.out.println("Enter a number."); }
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== ONLINE SHOPPING ===\n1.Register 2.Login 0.Exit");
            switch (number("Choice")) {
                case 1 -> {
                    Customer c = shop.register(ask("Name"), ask("Email"), ask("Password"), ask("Address"));
                    System.out.println(c != null ? "Registered. Please login." : "Invalid or existing details.");
                }
                case 2 -> {
                    Customer c = shop.login(ask("Email"), ask("Password"));
                    if (c == null) System.out.println("Wrong email or password.");
                    else menu(c);
                }
                case 0 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    static void menu(Customer c) {
        while (true) {
            System.out.println("\nHello " + c.name
                + "\n1.Products 2.Search 3.Details 4.Add/Update/Remove cart 5.View cart"
                + "\n6.Place order 7.My orders 8.Review 9.Profile 0.Logout");
            switch (number("Choice")) {
                case 1 -> shop.products.forEach(System.out::println);
                case 2 -> {
                    var found = shop.search(ask("Name or category"));
                    if (found.isEmpty()) System.out.println("Nothing found.");
                    else found.forEach(System.out::println);
                }
                case 3 -> details();
                case 4 -> {
                    Product p = pick();
                    if (p != null) System.out.println(c.cart.setQuantity(p, number("Quantity (0 removes)"))
                            ? "Cart updated." : "Invalid quantity or not enough stock.");
                }
                case 5 -> showCart(c);
                case 6 -> order(c);
                case 7 -> orders(c);
                case 8 -> {
                    Product p = pick();
                    if (p != null) System.out.println(shop.addReview(c, p, number("Rating 1-5"), ask("Comment"))
                            ? "Review saved." : "Buy the product first and rate 1-5.");
                }
                case 9 -> {
                    System.out.println(c.name + " | " + c.email + " | " + c.address);
                    String name = ask("New name (Enter to keep)");
                    String address = ask("New address (Enter to keep)");
                    if (!name.isEmpty()) c.name = name;
                    if (!address.isEmpty()) c.address = address;
                }
                case 0 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    static Product pick() {
        Product p = shop.product(number("Product id"));
        if (p == null) System.out.println("No such product.");
        return p;
    }
    static void details() {
        Product p = pick();
        if (p == null) return;
        System.out.println(p + "\n" + p.description);
        for (Review r : shop.reviews)
            if (r.product() == p)
                System.out.println("  " + r.rating() + "/5 " + r.customer().name + ": " + r.comment());
    }
    static void showCart(Customer c) {
        if (c.cart.items.isEmpty()) { System.out.println("Cart is empty."); return; }
        for (CartItem i : c.cart.items)
            System.out.println(i.product.id + ". " + i.product.name + " x" + i.quantity + " = Rs." + i.subtotal());
        System.out.println("Total: Rs." + c.cart.total());
    }
    static void order(Customer c) {
        showCart(c);
        if (c.cart.items.isEmpty()) return;
        String method = switch (number("Pay by 1.UPI 2.Card 3.COD (0 cancels)")) {
            case 1 -> "UPI"; case 2 -> "CARD"; case 3 -> "COD"; default -> null;
        };
        if (method == null) { System.out.println("Cancelled."); return; }
        String address = ask("Shipping address (Enter for profile address)");
        Order o = shop.placeOrder(c, method, address.isEmpty() ? c.address : address);
        System.out.println(o != null ? "Order #" + o.id() + " placed." : "Not enough stock.");
    }
    static void orders(Customer c) {
        boolean any = false;
        for (Order o : shop.orders) {
            if (o.customer() != c) continue;
            any = true;
            System.out.println("Order #" + o.id() + " | Rs." + o.payment().amount() + " | "
                + o.payment().method() + " " + o.payment().status() + " | "
                + o.shipping().status() + " to " + o.shipping().address());
            for (OrderItem i : o.items())
                System.out.println("  " + i.product().name + " x" + i.quantity() + " @ Rs." + i.unitPrice());
        }
        if (!any) System.out.println("No orders yet.");
    }
}
