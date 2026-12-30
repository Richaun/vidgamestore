# Video Game Store API

A Spring Boot and MySQL backend for an online video game store.

## Features
- Register and log in with JWT authentication
- Browse and filter games and accessories
- Admin-only management of categories and products
- Shopping cart saved for each user
- View and update your profile

## Tech
Java 17, Spring Boot, Spring Security, Spring Data JPA, MySQL, JUnit, Mockito

## Screenshots
![Home page](screenshot/home.png)
![Shopping cart](screenshot/cart.png)
![Profile](screenshot/profile.png)

## Interesting code
Adding a game already in your cart raises its quantity instead of creating a second row.

```java
if (row == null)
{
    row = new CartItem();
    row.setUserId(userId);
    row.setProductId(productId);
    row.setQuantity(1);
}
else
{
    row.setQuantity(row.getQuantity() + 1);
}
```

## Bugs fixed
- Search was hiding non-featured products
- Stock was not saved when updating a product

## Future features
1. Checkout and order history
2. Search by game name
3. Wishlist
4. Product reviews and ratings

## How it works
```mermaid
flowchart LR
    W[Website or Insomnia] --> C[Controllers]
    C --> S[Services]
    S --> R[Repositories]
    R --> D[(MySQL database)]
```