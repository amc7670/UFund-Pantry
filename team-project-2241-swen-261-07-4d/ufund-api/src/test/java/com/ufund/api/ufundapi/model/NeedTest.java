package com.ufund.api.ufundapi.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.ufund.api.ufundapi.model.Need;

/**
 * The unit test suite for the Need class
 * 
 * @author Emily Santillanes
 */
public class NeedTest {
    /**
     * Tests the constructor
     */
    @Test
    public void testCtor() {
        // Setup
        int expectedId = 50;
        String expectedName = "Thing";
        int expectedCost = 25;
        int expectedQty = 5;
        String expectedType = "Stuff";

        // Invoke
        Need need = new Need(expectedId,expectedName,expectedCost,expectedQty,expectedType);

        // Analyze
        Assertions.assertAll(
            ()->Assertions.assertEquals(expectedId, need.getID()),
            ()->Assertions.assertEquals(expectedName, need.getName()),
            ()->assertEquals(expectedCost, need.getCost()),
            ()->assertEquals(expectedQty, need.getQuantity()),
            ()->assertEquals(expectedType, need.getType())
        );        
    }

    /**
     * Tests the setters
     */
    @Test
    public void testSetters(){
        int id = 56;
        String name = "Apples";
        int cost = 3;
        int qty = 15;
        String type = "Fruit";
        Need need = new Need(id, name, cost, qty, type);

        int expectedId = 87;
        String expectedName = "Celery";
        int expectedCost = 7;
        int expectedQty = 24;
        String expectedType = "Vegetables";

        need.setID(expectedId);
        need.setName(expectedName);
        need.setCost(expectedCost);
        need.setQuantity(expectedQty);
        need.setType(expectedType);

        // Analyze
        Assertions.assertAll(
            ()->assertEquals(expectedId,need.getID()),
            ()->assertEquals(expectedName,need.getName()),
            ()->assertEquals(expectedCost, need.getCost()),
            ()->assertEquals(expectedQty, need.getQuantity()),
            ()->assertEquals(expectedType, need.getType())
        );
        
    }

    /**
     * Tests the toString()
     */
    @Test
    public void testToString() {
        int id = 51;
        String name = "Cookies";
        int cost = 10;
        int qty = 65;
        String type = "Snacks";
        String expectedString = String.format(Need.STRING_FORMAT,id,name, cost, qty, type);
        Need need = new Need(id,name, cost, qty, type);

        assertEquals(expectedString,need.toString());
    }

    /**
     * Tests the equals with two object with copied attributes
     */
    @Test
    public void testEqualsSame(){
        int id = 51;
        String name = "Cookies";
        int cost = 10;
        int qty = 65;
        String type = "Snacks";
        Need need = new Need(id,name, cost, qty, type);
        Need need2 = new Need(id,name, cost, qty, type);
        assertEquals(need, need2);
    }

    /**
     * Tests the equals with two object with different attributes
     */
    @Test
    public void testEqualsDifferent(){
        int id1 = 51;
        String name1 = "Cookies";
        int cost1 = 10;
        int qty1 = 65;
        String type1 = "Desserts";
        int id2 = 52;
        String name2 = "Chips";
        int cost2 = 11;
        int qty2 = 64;
        String type2 = "Snacks";
        Need need = new Need(id1,name1, cost1, qty1, type1);
        Need need2 = new Need(id2,name2, cost2, qty2, type2);
        assertNotEquals(need, need2);
    }

    /**
     * Tests the equals with two object with different IDs
     */
    @Test
    public void testEqualsDifferentId(){
        int id = 51;
        String name = "Cookies";
        int cost = 10;
        int qty = 65;
        String type = "Desserts";
        int id2 = 52;
        Need need = new Need(id,name, cost, qty, type);
        Need need2 = new Need(id2, name, cost, qty, type);
        assertNotEquals(need, need2);
    }

    /**
     * Tests the equals with two object with different names
     */
    @Test
    public void testEqualsDifferentName(){
        int id = 51;
        String name = "Cookies";
        int cost = 10;
        int qty = 65;
        String type = "Desserts";
        String name2 = "Cake";
        Need need = new Need(id,name, cost, qty, type);
        Need need2 = new Need(id, name2, cost, qty, type);
        assertNotEquals(need, need2);
    }

    /**
     * Tests the equals with two object with different costs
     */
    @Test
    public void testEqualsDifferentCost(){
        int id = 51;
        String name = "Cookies";
        int cost = 10;
        int qty = 65;
        String type = "Desserts";
        int cost2 = 15;
        Need need = new Need(id,name, cost, qty, type);
        Need need2 = new Need(id, name, cost2, qty, type);
        assertNotEquals(need, need2);
    }

    /**
     * Tests the equals with two object with different quantity
     */
    @Test
    public void testEqualsDifferentQty(){
        int id = 51;
        String name = "Cookies";
        int cost = 10;
        int qty = 65;
        String type = "Desserts";
        int qty2 = 52;
        Need need = new Need(id,name, cost, qty, type);
        Need need2 = new Need(id, name, cost, qty2, type);
        assertNotEquals(need, need2);
    }

    /**
     * Tests the equals with two object with different type
     */
    @Test
    public void testEqualsDifferentType(){
        int id = 51;
        String name = "Cookies";
        int cost = 10;
        int qty = 65;
        String type = "Desserts";
        String type2 = "Sweets";
        Need need = new Need(id,name, cost, qty, type);
        Need need2 = new Need(id, name, cost, qty, type2);
        assertNotEquals(need, need2);
    }

    /**
     * Tests the equals with one Need and an Object[]
     */
    @SuppressWarnings("unlikely-arg-type")
    @Test
    public void testEqualsDiffObject(){
        int id = 51;
        String name = "Cookies";
        int cost = 10;
        int qty = 65;
        String type = "Desserts";
        Need need = new Need(id,name, cost, qty, type);
        Object[] need2 = {id, name, cost, qty, type};
        assertNotEquals(need, need2);
    }
}
