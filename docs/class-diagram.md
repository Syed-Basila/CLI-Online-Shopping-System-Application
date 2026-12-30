# Class Diagram
```mermaid
classDiagram
    class Customer { int id; String name; String email; String password; String address }
    class Category { int id; String name }
    class Product { int id; String name; String description; int price; int stock }
    class Cart { setQuantity(Product, int) boolean; find(int) CartItem; total() int }
    class CartItem { int quantity; subtotal() int }
    class Order { int id }
    class OrderItem { int quantity; int unitPrice }
    class Payment { String method; int amount; String status }
    class Shipping { String address; String status }
    class Review { int rating; String comment }
    class ShopService { register() Customer; login() Customer; search(String) ArrayList; product(int) Product; placeOrder() Order; hasPurchased() boolean; addReview() boolean }
    Customer "1" *-- "1" Cart
    Cart "1" *-- "*" CartItem
    CartItem "*" --> "1" Product
    Product "*" --> "1" Category
    Order "*" --> "1" Customer
    Order "1" *-- "1..*" OrderItem
    OrderItem "*" --> "1" Product
    Order "1" *-- "1" Payment
    Order "1" *-- "1" Shipping
    Review "*" --> "1" Customer
    Review "*" --> "1" Product
    ShopService o-- "*" Customer
    ShopService o-- "*" Product
    ShopService o-- "*" Order
    ShopService o-- "*" Review
    Main ..> ShopService
```
