
package com.example.demo.model;

public class Customer extends User {

    private Cart cart;

    public Customer() {
        super();
    }

    public Customer(long userId, String username, String contactNo) {
        super(userId, username, contactNo);
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }
}
