public class Customer {
    final int id;
    final String email, password;
    String name, address;
    final Cart cart = new Cart();
    Customer(int id, String name, String email, String password, String address) {
        this.id = id; this.name = name; this.email = email;
        this.password = password; this.address = address;
    }
}
