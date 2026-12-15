package com.first;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.first.User;
import com.first.EcommerceService;

public class EcommerceTest {

    EcommerceService service = new EcommerceService();

    @Test
    public void testValidLogin() {

        Assert.assertTrue(service.loginUser("admin", "12345"));

        System.out.println("Valid Login Successful");
    }

    @Test
    public void testInvalidLogin() {

        Assert.assertFalse(service.loginUser("admin", "wrong"));

        System.out.println("Invalid Login Test Passed");
    }

    @Test
    public void testValidRegistration() {

        User user = new User("Saraswati", "test@gmail.com", "123456");

        Assert.assertTrue(service.registerUser(user));

        System.out.println("Registration Successful");
    }

    @Test
    public void testInvalidRegistration() {

        User user = new User("", "testgmail.com", "123");

        Assert.assertFalse(service.registerUser(user));

        System.out.println("Invalid Registration Test Passed");
    }

    @Test
    public void testViewProducts() {

        Assert.assertEquals(
                service.viewProducts(),
                "Laptop, Mobile, Headphones"
        );

        System.out.println("Products Displayed Successfully");
    }

    @Test
    public void testSearchProduct() {

        Assert.assertTrue(service.search("Laptop"));

        System.out.println("Product Search Successful");
    }

    @Test
    public void testLogout() {

        Assert.assertTrue(service.logoutUser());

        System.out.println("Logout Successful");
    }
}