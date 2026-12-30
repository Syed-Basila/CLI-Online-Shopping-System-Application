public class CartItem {
    final Product product;
    int quantity;
    CartItem(Product product, int quantity) { this.product = product; this.quantity = quantity; }
    int subtotal() { return product.price * quantity; }
}
