package com.first;

public class Ecommerce {

    public boolean login(String username, String password) {

        return username.equals("admin") && password.equals("12345");
    }

    public String products() {

        return "Laptop, Mobile, Headphones";
    }

    public boolean searchProduct(String product) {

        return products().toLowerCase().contains(product.toLowerCase());
    }

    public boolean payment(double amount) {

        return amount > 0;
    }

    public boolean logout() {

        return true;
    }
}