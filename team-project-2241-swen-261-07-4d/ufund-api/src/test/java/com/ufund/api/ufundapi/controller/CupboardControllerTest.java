package com.ufund.api.ufundapi.controller;
import com.ufund.api.ufundapi.controller.CupboardController;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.persistence.CupboardDAO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * The unit test suite for the CupboardController class
 */
public class CupboardControllerTest {
    private CupboardController cupboardController;
    private CupboardDAO mockCupboardDAO;

    /**
     * Before each test, create a new CupboardController object and inject
     * a mock cupboard DAO
     */
    @BeforeEach
    public void setup(){
        mockCupboardDAO = mock(CupboardDAO.class);
        cupboardController = new CupboardController(mockCupboardDAO);
    }

    /**
     * Tests getNeed()
     */
    @Test
    public void testGetNeed() throws IOException {
        Need need = new Need(99,"Cashew",28,50,"Food");
        // When the same name is passed in, our mock Cupboard DAO will return the Need
        when(mockCupboardDAO.getNeed(need.getID())).thenReturn(need);

        ResponseEntity<Need> response = cupboardController.getNeed(need.getID());

        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals(need,response.getBody());

    }

    /**
     * Tests getNeed() when the need is nonexistent
     */
    @Test
    public void testGetNeedNotFound() throws IOException{
        int id = 99;
        // When the same name is passed in, our mock cupboard DAO will return null, simulating
        // no need found
        when(mockCupboardDAO.getNeed(id)).thenReturn(null);

        ResponseEntity<Need> response = cupboardController.getNeed(id);

        assertEquals(HttpStatus.NOT_FOUND,response.getStatusCode());
    }

    /**
     * Tests getNeed() when there's an exception
     */
    @Test
    public void testGetNeedHandleException() throws IOException{
        int id =99;
        doThrow(new IOException()).when(mockCupboardDAO).getNeed(id);

        ResponseEntity<Need> response = cupboardController.getNeed(id);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
    }

    /**
     * Tests getNeeds()
     */
    @Test
    public void testGetNeeds() throws IOException { // getNeeds may throw IOException
        // Setup
        List<Need> needs = new ArrayList<>();
        needs.add(new Need(1,"Ice Cream", 5, 30, "Food"));
        needs.add(new Need(2,"Apples", 3, 65, "Food"));
        // When getNeeds is called return the needs created above
        when(mockCupboardDAO.getNeeds()).thenReturn(needs);

        // Invoke
        ResponseEntity<List<Need>> response = cupboardController.getNeeds();

        // Analyze
        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals(needs,response.getBody());
    }

    /**
     * Tests getNeeds() when there's an exception
     */
    @Test
    public void testGetNeedsHandleException() throws IOException { // getNeeds may throw IOException
        // Setup
        // When getNeeds is called on the Mock Cupboard DAO, throw an IOException
        doThrow(new IOException()).when(mockCupboardDAO).getNeeds();

        // Invoke
        ResponseEntity<List<Need>> response = cupboardController.getNeeds();

        // Analyze
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
    }

    /**
     * Tests deleteNeed()
     */
    @Test
    public void testDeleteNeed() throws IOException{
        int id = 1;
        when(mockCupboardDAO.deleteNeed(id)).thenReturn(true);
        ResponseEntity<Need> response =cupboardController.deleteNeed(id);
        assertEquals(HttpStatus.OK,response.getStatusCode());
    }

    /**
     * Tests deleteNeed() when the need is nonexistent
     */
    @Test
    public void testDeleteNeedNotFound() throws IOException{
        int id = 1;
        when(mockCupboardDAO.deleteNeed(id)).thenReturn(false); //forces the function to fail
        ResponseEntity<Need> response =cupboardController.deleteNeed(id);
        assertEquals(HttpStatus.NOT_FOUND,response.getStatusCode());
    }

    /**
     * Tests deleteNeed() when there's an exception
     */
    @Test
    public void testDeleteNeedHandelException() throws IOException{
    int id =1;
    doThrow (new IOException()).when(mockCupboardDAO).deleteNeed(id);//throws exception
    ResponseEntity<Need> response =cupboardController.deleteNeed(id);
    assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
    }

    /**
     * Tests createNeed()
     */
    //Ryan
    @Test
    public void testCreateNeed() throws IOException{
        int id = 1;
        String name = "Pringles";
        int cost = 8;
        int quantity = 2;
        String type = "Food";
        Need need = new Need(id, name, cost, quantity, type);
        ResponseEntity<Need> response = cupboardController.createNeed(need);
        assertEquals(HttpStatus.CREATED,response.getStatusCode());
    }

    /**
     * Tests createNeed() when there's a conflict
     */
    //Ryan
    @Test
    public void testCreateNeedConflict() throws IOException{
        int id = 1;
        String name = "Pringles";
        int cost = 8;
        int quantity = 2;
        String type = "Food";
        Need need = new Need(id, name, cost, quantity, type);
        when(mockCupboardDAO.getNeed(id)).thenReturn(need);
        ResponseEntity<Need> response = cupboardController.createNeed(need);
        assertEquals(HttpStatus.CONFLICT,response.getStatusCode());
    }

    /**
     * Tests createNeed() when there's an exception
     */
    //Ryan
    @Test
    public void testCreateNeedHandleException() throws IOException{
        int id = 1;
        String name = "Pringles";
        int cost = 8;
        int quantity = 2;
        String type = "Food";
        Need need = new Need(id, name, cost, quantity, type);
        doThrow(new IOException()).when(mockCupboardDAO).createNeed(id, name, cost, quantity, type);
        ResponseEntity<Need> response = cupboardController.createNeed(need);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
    }

    /**
     * Tests searchNeeds()
     */
    //Cristina
    @Test
    public void testSearchNeeds() throws IOException { 
        String searchString = "ple";
        Need[] needs = new Need[2];
        needs[0] = new Need(1,"Apple",5,1,"Food");
        needs[1] = new Need(2,"Snapple",10,1,"Food");
       
        when(mockCupboardDAO.searchNeed(searchString)).thenReturn(needs);

        ResponseEntity<Need[]> response = cupboardController.searchNeeds(searchString);

        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals(needs,response.getBody());
    }

    /**
     * Tests searchNeeds() when the text doesn't match anything
     */
    //Cristina
    @Test
    public void testSearchNeedsNotFound() throws IOException { 
        String searchString = "bweh";
        Need[] needs = new Need[2];
        needs[0] = new Need(1,"Apple",5,1,"Food");
        needs[1] = new Need(2,"Snapple",10,1,"Food");
       
        when(mockCupboardDAO.searchNeed(searchString)).thenReturn(null);

        ResponseEntity<Need[]> response = cupboardController.searchNeeds(searchString);

        assertEquals(HttpStatus.NOT_FOUND,response.getStatusCode());
        assertEquals(null,response.getBody());
    }

    /**
     * Tests searchNeeds() when there's an exception
     */
    //Cristina
    @Test
    public void testSearchNeedsHandleException() throws IOException {
        String searchString = "an";
        doThrow(new IOException()).when(mockCupboardDAO).searchNeed(searchString);

        ResponseEntity<Need[]> response = cupboardController.searchNeeds(searchString);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
    }

    /**
     * Tests updateNeeds()
     */
    //Ian
    @Test
    public void testUpdateNeeds() throws IOException{
        Need existingNeed = new Need(1,"Ice Cream", 15, 3,"Food");
        Need updatedNeed = new Need(1,"Puddle", 5, 1,"Food");

        when(mockCupboardDAO.getNeed(existingNeed.getID())).thenReturn(existingNeed);
        when(mockCupboardDAO.updateNeed(existingNeed)).thenReturn(existingNeed);

        ResponseEntity<Need> response = cupboardController.updateNeed(updatedNeed);

        assertEquals(HttpStatus.OK,response.getStatusCode());
        assertEquals(existingNeed,response.getBody());
    }

    /**
     * Tests updateNeeds() when the need is not found
     */
    //Ian
    @Test
    public void testUpdateNeedsNotFound() throws IOException{
        Need updatedNeed = new Need(1,"Ice Cream", 15, 3,"Food");

        when(mockCupboardDAO.getNeed(updatedNeed.getID())).thenReturn(null);

        ResponseEntity<Need> response = cupboardController.updateNeed(updatedNeed);

        assertEquals(HttpStatus.NOT_FOUND,response.getStatusCode());
    }

    /**
     * Tests updateNeeds() when there's an exception
     */
    //Ian
    @Test
    public void testUpdateNeedsHandleException() throws IOException{
        Need updatedNeed = new Need(1,"Ice Cream", 15, 3,"Food");

        when(mockCupboardDAO.getNeed(updatedNeed.getID())).thenThrow(new IOException());

        ResponseEntity<Need> response = cupboardController.updateNeed(updatedNeed);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR,response.getStatusCode());
    }
}