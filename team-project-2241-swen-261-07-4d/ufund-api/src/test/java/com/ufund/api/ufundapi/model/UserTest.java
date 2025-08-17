package com.ufund.api.ufundapi.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * The unit test suite for the User class
 * 
 * @author Emily Santillanes
 */
public class UserTest {
    /**
     * Tests the constructor
     */
    @Test
    public void testCtor() {
        String expectedName = "user1";
        List<Integer> expectedBasket = new ArrayList<>();
        List<String> expectedPrevBasket = new ArrayList<>();

        User user = new User(expectedName, expectedBasket, expectedPrevBasket);

        // Analyze
        Assertions.assertAll(
            ()->assertEquals(expectedName, user.getUserName()),
            ()->assertEquals(expectedBasket, user.getBasket()),
            ()->assertEquals(expectedPrevBasket, user.getPrevBasket())
        );        
    }

    /**
     * Tests setUserName
     */
    @Test
    public void testSetUserName(){
        String name = "user1";
        List<Integer> basket = new ArrayList<>();
        List<String> prevBasket = new ArrayList<>();
        User user = new User(name, basket, prevBasket);

        String newName = "diffUserName";

        user.setUserName(newName);
        
        Assertions.assertAll(
            ()->assertEquals(newName,user.getUserName())
        );
        
    }

    /**
     * Tests getBasket when the user's basket is empty
     */
    @Test
    public void testGetBasketEmpty() {
        String name = "user1";
        List<Integer> basket = new ArrayList<>();
        List<String> prevBasket = new ArrayList<>();
        User user = new User(name, basket, prevBasket);

        assertEquals(basket, user.getBasket());
    }

    /**
     * Tests getBasket when the user's basket contains items
     */
    @Test
    public void testGetBasket() {
        String name = "user1";
        List<Integer> basket = new ArrayList<>();
        List<String> prevBasket = new ArrayList<>();

        User user = new User(name, basket, prevBasket);

        user.addNeedToBasket(2);
        user.addNeedToBasket(4);

        assertEquals(basket, user.getBasket());
    }

    /**
     * Tests getPrevBasket when the user's previous basket is empty
     */
    @Test
    public void testGetPrevBasketEmpty() {
        String name = "user1";
        List<Integer> basket = new ArrayList<>();
        List<String> prevBasket = new ArrayList<>();
        User user = new User(name, basket, prevBasket);

        assertEquals(prevBasket, user.getPrevBasket());
    }

    /**
     * Tests getPrevBasket when the user's previous basket contains items
     */
    @Test
    public void testGetPrevBasket() {
        String name = "user1";
        List<Integer> basket = new ArrayList<>();
        List<String> prevBasket = new ArrayList<>();

        User user = new User(name, basket, prevBasket);

        user.addNeedToBasket(2);
        user.addNeedToBasket(4);

        user.checkout();

        assertEquals(prevBasket, user.getPrevBasket());
    }

    /**
     * Tests addNeedToBasket
     */
    @Test
    public void testAddNeedToBasketTrue(){
        String name = "user1";
        List<Integer> basket = new ArrayList<>();
        List<String> prevBasket = new ArrayList<>();

        User user = new User(name, basket, prevBasket);

        user.addNeedToBasket(2);
        
        assertEquals(basket, user.getBasket());
    }


    /**
     * Tests addNeedToPrevBasket
     */
    @Test
    public void testAddNeedToPrevBasket(){
        String name = "user1";
        List<Integer> basket = new ArrayList<>();
        List<String> prevBasket = new ArrayList<>();

        User user = new User(name, basket, prevBasket);

        user.addNeedToPrevBasket("need1");
        
        assertEquals(prevBasket, user.getPrevBasket());
    }



    /**
     * Tests removeNeedFromBasket
     */
    @Test
    public void testRemoveNeedFromBasket(){
        String name = "user1";
        List<Integer> basket = new ArrayList<>();
        List<String> prevBasket = new ArrayList<>();

        User user = new User(name, basket, prevBasket);

        user.addNeedToBasket(2);
        user.removeNeedFromBasket(2);
        assertEquals(new ArrayList<>(), user.getBasket());
    }

    /**
     * Tests checkout when basket is empty
     */
    @Test
    public void testCheckoutEmptyBasket(){
        String name = "user1";
        List<Integer> basket = new ArrayList<>();
        List<String> prevBasket = new ArrayList<>();

        User user = new User(name, basket, prevBasket);
        boolean checkoutResults = user.checkout();
        Assertions.assertAll(
            ()->assertEquals(new ArrayList<>(), user.getBasket()),
            ()->assertEquals(new ArrayList<>(), user.getPrevBasket()),
            ()->assertFalse(checkoutResults)
        );
    }

     /**
     * Tests checkout when basket is not empty
     */
    @Test
    public void testCheckout(){
        String name = "user1";
        List<Integer> basket = new ArrayList<>();
        List<String> prevBasket = new ArrayList<>();

        User user = new User(name, basket, prevBasket);

        user.addNeedToBasket(2);
        user.addNeedToBasket(3);
        boolean checkoutResults = user.checkout();

        List<Integer> expectedPrevBasket = new ArrayList<>();
        expectedPrevBasket.add(2);
        expectedPrevBasket.add(3);

        Assertions.assertAll(
            ()->assertEquals(new ArrayList<>(), user.getBasket()),
            ()->assertTrue(checkoutResults)
        );
    }
    
}
