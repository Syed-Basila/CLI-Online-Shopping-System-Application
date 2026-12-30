# CLI-Online-Shopping-System-Application
# Online Shopping System (Java CLI)

A menu-driven shopping application. All data is stored in `ArrayList`s...

## Features
- Register, login, update profile
- List, search (name or category) and view products
- Add, update and remove cart items
- Place multi-product orders and view them
- Payment (UPI, Card, COD, simulated) and shipping details
- Ratings and reviews for purchased products only

## Design
1. ER diagram: the data and relationships
2. Class diagram: entities turned into Java classes
3. `src/`: the CLI application

## ER Diagram
![ER diagram](docs/er-diagram.png)

## Class Diagram
![Class diagram](docs/class-diagram.png)

## Run (JDK 17+)
```bash
javac -d out src/*.java
java -cp out Main
```

## Try it
Register, login, then: `4` (product 3, quantity 1), `6` (payment 1), `7`, `8` (product 3).

## Structure
- `Main.java`: menus and input
- `ShopService.java`: ArrayList storage and business rules
- Other files: one entity each

## Limitations
Data is lost on exit, passwords are kept as plain text in memory, payments are simulated and shipping status stays at PROCESSING.
