package com.ufund.api.ufundapi.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

import com.ufund.api.ufundapi.persistence.UserFileDAO;

/**
 * The unit test suite for the AuthService class
 * 
 * @author Emily Santillanes
 */
public class AuthServiceTest {
    private Map<String, User> usersMap;
    private UserFileDAO mockUserFileDAO;
    private AuthService authService;

    /**
     * Setup done before each test
     */
    @BeforeEach
    public void setup() {
        usersMap=new TreeMap<>();
        mockUserFileDAO = mock(UserFileDAO.class);
        authService = new AuthService(mockUserFileDAO);        
    }

    /**
     * Tests login when a new user must be created
     */
    @Test
    public void testLoginNewUser() throws IOException{
        String name = "user1";
        String sessionId = "sessionId";
        authService.login(name, sessionId);
        Assertions.assertAll(
            ()->assertEquals(mockUserFileDAO.createUser(name), usersMap.get(sessionId))
        );
    }

    /**
     * Tests login when a user already exists
     * @throws IOException
     */
    @Test
    public void testLogin() throws IOException{
        String name = "user1";
        String sessionId = "sessionId";

        authService.login(name, sessionId);

        String newSessionId = "newSessionId";

        authService.login(name, newSessionId);


        Assertions.assertAll(
            ()->assertEquals(mockUserFileDAO.getUser(name), usersMap.get(newSessionId)),
            ()->assertNull(usersMap.get(sessionId))
        );

    }

    /**
     * Tests findUser when the user does not exist
     * @throws IOException
     */
    @Test
    public void testFindUserNull() throws IOException{
        String name = "user1";
        String sessionId = "sessionId";

        mockUserFileDAO.createUser(name);
        usersMap.put(sessionId, mockUserFileDAO.getUser(name));

        String fakeSessionId = "fakeId";

        User userFound = authService.findUser(fakeSessionId);

        assertNull(userFound);
    }

    /**
     * Tests findUser when the user exists in the usersMap
     * @throws IOException
     */
    @Test
    public void testFindUser() throws IOException{
        String name = "user1";
        String sessionId = "sessionId";

        mockUserFileDAO.createUser(name);
        usersMap.put(sessionId, mockUserFileDAO.getUser(name));

        User userFound = authService.findUser(sessionId);

        Assertions.assertAll(
            ()->assertEquals(usersMap.get(sessionId), userFound)
        );
    }
}
