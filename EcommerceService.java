package com.first;

public class EcommerceService {

    Ecommerce ecommerce = new Ecommerce();

    public boolean loginUser(String username, String password) {

        return ecommerce.login(username, password);
    }

    public boolean registerUser(User user) {

        return !user.getName().isEmpty()
                && user.getEmail().contains("@")
                && user.getPassword().length() >= 6;
    }

    public String viewProducts() {

        return ecommerce.products();
    }

    public boolean search(String product) {

        return ecommerce.searchProduct(product);
    }

    public boolean makePayment(double amount) {

        return ecommerce.payment(amount);
    }

    public boolean logoutUser() {

        return ecommerce.logout();
    }
}