import java.util.ArrayList;

public record Order(int id, Customer customer, ArrayList<OrderItem> items,
                    Payment payment, Shipping shipping) {}
