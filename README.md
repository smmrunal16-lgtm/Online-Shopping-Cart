# 🛒 Online Shopping Cart (Java)

A console-based shopping cart built with Java Collections Framework using **ArrayList** and **HashMap**.

## Features
- Browse a sample product catalogue
- Add products and quantities to cart
- View cart with unit price and subtotal
- Update quantities or remove products
- Calculate total price
- Checkout with a clear bill
- Validate menu choices, product IDs and quantities

## Collections Used
- **ArrayList<Product>** – stores products currently in the cart.
- **HashMap<Integer, Integer>** – maps product IDs to quantities.
- **HashMap<Integer, Double>** – maps product IDs to unit prices.
- **LinkedHashMap<Integer, Product>** – keeps the sample catalogue in display order.

## Project Structure
```
Online-Shopping-Cart/
├── src/
│   ├── Product.java
│   ├── ShoppingCart.java
│   └── Main.java
├── .gitignore
└── README.md
```

## Requirements
- Java JDK 8 or later
- Terminal / Command Prompt or a Java IDE

## Compile and Run
Run these commands from the project root:

```bash
javac -d out src/*.java
java -cp out Main
```

## Sample Catalogue
| ID | Product | Price |
|---:|---|---:|
| 101 | Wireless Mouse | ₹499.00 |
| 102 | Keyboard | ₹799.00 |
| 103 | Headphones | ₹1,299.00 |
| 104 | USB Cable | ₹199.00 |
| 105 | Laptop Stand | ₹899.00 |

## Learning Outcomes
- Understand ArrayList and HashMap
- Work with Java classes and objects
- Implement add, update, remove and view operations
- Calculate cart totals using collection data

## Author
**smmrunal16-lgtm**

---
*Educational console application only; it does not process real payments or place real orders.*
