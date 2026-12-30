# ER Diagram
```mermaid
erDiagram
    CUSTOMER ||--|| CART : owns
    CART ||--o{ CART_ITEM : contains
    PRODUCT ||--o{ CART_ITEM : "added as"
    CATEGORY ||--o{ PRODUCT : groups
    CUSTOMER ||--o{ ORDER : places
    ORDER ||--|{ ORDER_ITEM : contains
    PRODUCT ||--o{ ORDER_ITEM : "ordered as"
    ORDER ||--|| PAYMENT : has
    ORDER ||--|| SHIPPING : has
    CUSTOMER ||--o{ REVIEW : writes
    PRODUCT ||--o{ REVIEW : receives
    CUSTOMER { int id PK
        string name
        string email UK
        string password
        string address }
    CATEGORY { int id PK
        string name }
    PRODUCT { int id PK
        int category_id FK
        string name
        string description
        int price
        int stock }
    CART { int customer_id PK, FK }
    CART_ITEM { int customer_id PK, FK
        int product_id PK, FK
        int quantity }
    ORDER { int id PK
        int customer_id FK }
    ORDER_ITEM { int order_id PK, FK
        int product_id PK, FK
        int quantity
        int unit_price }
    PAYMENT { int order_id PK, FK
        string method
        int amount
        string status }
    SHIPPING { int order_id PK, FK
        string address
        string status }
    REVIEW { int customer_id PK, FK
        int product_id PK, FK
        int rating
        string comment }
```
