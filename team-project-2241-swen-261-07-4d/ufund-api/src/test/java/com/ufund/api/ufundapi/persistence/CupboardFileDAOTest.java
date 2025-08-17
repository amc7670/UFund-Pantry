package com.ufund.api.ufundapi.persistence;
import static org.junit.jupiter.api.Assertions.*;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Need;

import com.ufund.api.ufundapi.persistence.CupboardFileDAO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * The unit test suite for the CupboardFileDAO class
 */
public class CupboardFileDAOTest {
    CupboardFileDAO cupboardFileDAO;
    Need[] testNeeds;
    ObjectMapper mockObjectMapper;

    //Leah
    /**
     * Before each test, create a new cupboardFileDAO object to
     * test
     */
    @BeforeEach
    public void setCupboardFileDAO() throws IOException{
        mockObjectMapper = mock(ObjectMapper.class);
        testNeeds = new Need[3];
        testNeeds[0] = new Need(50,"star",50,3,"space");
        testNeeds[1] = new Need(51, "moon", 60,4,"space");
        testNeeds[2] = new Need(52,"plantet",70,5,"Bigger Space");

        when(mockObjectMapper.readValue(new File("dont_care.txt"),Need[].class)).thenReturn(testNeeds);
        cupboardFileDAO = new CupboardFileDAO("dont_care.txt",mockObjectMapper);
    }

    //Leah
    /**
     * Tests getNeed()
     */
    @Test
    public void testGetNeed(){
    Need need = cupboardFileDAO.getNeed(50);
    assertEquals(need,testNeeds[0]);
    }

    //Leah
    /**
     * Tests getNeed() when the need is nonexistent
     */
    @Test
    public void testGetNeedNotFound(){
        Need need = cupboardFileDAO.getNeed(49);
        assertNull(need);
    }

    //Leah
    /**
     * Tests deleteNeed()
     */
    @Test
    public void testDeleteNeed() throws IOException{
        boolean result = assertDoesNotThrow(()->cupboardFileDAO.deleteNeed(50),
                "Unexpected exception thrown");
        assertTrue(result);
        assertEquals(cupboardFileDAO.getNeeds().size(),testNeeds.length-1);

    }

    //Leah
    /**
     * Tests deleteNeed() when the need is nonexistent
     */
    @Test
    public void testDeleteNeedNotFound() throws IOException{
        boolean result =assertDoesNotThrow(() ->cupboardFileDAO.deleteNeed(49),
            "Unexpected exception thrown");
        assertFalse(result);
        assertEquals(cupboardFileDAO.getNeeds().size(),testNeeds.length);
    }

    //Ryan
    /**
     * Tests createNeed()
     */
    @Test
    public void testCreateNeed() throws IOException {
        Need expected = new Need(53, "solar system", 40, 2, "space");
        Need actual = cupboardFileDAO.createNeed(0, "solar system", 40, 2, "space");
        assertNotNull(actual);
        assertEquals(expected, actual);
    }
    
    //Ryan
    /**
     * Tests createNeed() when there's already the same need
     */
    @Test
    public void testCreateNeedAlreadyExists() throws IOException {
        Need already = cupboardFileDAO.createNeed(0, "solar system", 40, 2, "space");
        Need actual = cupboardFileDAO.createNeed(0, "solar system", 40, 2, "space");
        assertNull(actual);
    }

    //Emily
    /**
     * Tests getNeeds()
     */
    @Test
    public void testGetNeeds() throws IOException{
        List<Need> needs = cupboardFileDAO.getNeeds();
        assertEquals(needs.size(), testNeeds.length);
        for(int i=0; i<testNeeds.length; i++){
            assertEquals(needs.get(i), testNeeds[i]);
        }
    }

    //Cristina
    /**
     * Tests searchNeeds()
     */
    // @Test
    // public void testSearchNeeds() throws IOException{
    //     String searchString = "a";
    //     Need[] expectedNeeds = {testNeeds[0],testNeeds[2]};

    //     Need[] actualNeeds = cupboardFileDAO.searchNeed(searchString);

    //     assertEquals(expectedNeeds, actualNeeds);
    // }

    //Cristina
    /**
     * Tests searchNeeds() when the text doesn't match anything
     */
    // @Test
    // public void testSearchNeedsNull() throws IOException{
    //     String searchString = "bweh";

    //     Need[] actualNeeds = cupboardFileDAO.searchNeed(searchString);

    //     assertNull(actualNeeds);
    // }

    //Ian
    /**
     * Tests a succesful case of updateNeeds()
     */
    @Test
    public void testUpdateNeeds_success() throws IOException{
        Need updatedNeed = new Need(50,"updated star",55,3,"space");
        Need result = cupboardFileDAO.updateNeed(updatedNeed);
        assertNotNull(result);
        assertEquals(updatedNeed,result);
    }

    //Ian
    /**
     * Tests updateNeeds() when the need doesn't exist
     */
    @Test
    public void testUpdateNeeds_NonExistent() throws IOException{
        Need nonExistentNeed = new Need(49,"DNE",40,2,"space");
        Need result = cupboardFileDAO.updateNeed(nonExistentNeed);
        assertNull(result);
    }
}
