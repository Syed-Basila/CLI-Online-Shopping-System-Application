import java.util.ArrayList;

public class Cart {
    final ArrayList<CartItem> items = new ArrayList<>();

    CartItem find(int productId) {
        for (CartItem i : items) if (i.product.id == productId) return i;
        return null;
    }
    /** Sets the quantity of a product; 0 removes it. Returns false if not allowed. */
    boolean setQuantity(Product p, int qty) {
        if (qty < 0 || qty > p.stock) return false;
        CartItem item = find(p.id);
        if (qty == 0) items.remove(item);
        else if (item == null) items.add(new CartItem(p, qty));
        else item.quantity = qty;
        return true;
    }
    int total() {
        int sum = 0;
        for (CartItem i : items) sum += i.subtotal();
        return sum;
    }
}
