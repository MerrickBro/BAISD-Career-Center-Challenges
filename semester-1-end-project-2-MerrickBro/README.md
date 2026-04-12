# Semester 1 End Project 2

You will build a **Java console application** that simulates a simple point-of-sale (POS) system.  
Your program will display a store menu, allow the user to add/remove items from a cart, and print a receipt at checkout.

## Requirements (Must Have)

### 1) Store Items (Menu)

You must have **at least 6 store items**, each with:

- a **name**
- a **price**

You *should* use an `Item` class to hold item data. How you initialize the items is up to you.

---

### 2) Main Menu Loop

Your program must run in a loop until the user chooses to **Checkout** or **Exit**.

Your main menu must include these options:

1. View store items
2. Add item to cart
3. View cart
4. Remove item from cart
5. Checkout
6. Exit (no checkout)

---

### 3) Cart

Your cart must be stored using an `ArrayList`.

When a user adds an item, it must be stored in the cart and show up when viewing the cart.

---

### 4) View Cart + Subtotal

When the user chooses **View cart**, show:

- each item currently in the cart
- the **current subtotal**

---

### 5) Remove Item From Cart

Allow the user to remove an item by selecting its **cart index** (or cart number).

---

### 6) Checkout Receipt

When the user chooses **Checkout**, print a receipt that includes:

- all line items
- **subtotal**
- **tax**
- **total**

Use a constant tax rate, like:

```java
final double TAX_RATE = 0.06;
```

For exact grading specifications please see the rubric attached to the Canvas assignment.
