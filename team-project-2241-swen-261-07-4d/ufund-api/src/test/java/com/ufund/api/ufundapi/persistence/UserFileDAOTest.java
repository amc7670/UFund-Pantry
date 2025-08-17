package com.ufund.api.ufundapi.persistence;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.User;
import com.ufund.api.ufundapi.persistence.UserFileDAO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class UserFileDAOTest {
    UserFileDAO userFileDAO;
    User[] testUsers;
    ObjectMapper mockObjectMapper;
    List<Integer> nullList = new ArrayList<>();

    @BeforeEach
    public void setuserFileDAO() throws IOException {
        mockObjectMapper = mock(ObjectMapper.class);
        testUsers = new User[3];
        testUsers[0] = new User("user1",null,null);
        testUsers[1] = new User("user2", null,null);
        testUsers[2] = new User("user3",null,null);

        when(mockObjectMapper.readValue(new File("dont_care.txt"),User[].class)).thenReturn(testUsers);
        userFileDAO = new UserFileDAO("dont_care.txt",mockObjectMapper);
    }


    @Test
    public void testGetUser(){
        User user = userFileDAO.getUser("user1");
        assertEquals(user,testUsers[0]);
    }


    @Test
    public void testGetUserNotFound(){
        User user = userFileDAO.getUser("user5");
        assertNull(user);
    }

    @Test
    public void testCreateuser() throws IOException {
        String expectedName = "user4";
        List<Integer> expectedBasket = new ArrayList<>();
        List<Integer> expectedPrevBasket = new ArrayList<>();
        User actual = userFileDAO.createUser("user4");
        assertNotNull(actual);
        assertEquals(expectedName, actual.getUserName());
        assertEquals(expectedBasket, actual.getBasket());
        assertEquals(expectedPrevBasket, actual.getPrevBasket());
    }

    @Test
    public void testCreateUserAlreadyExists() throws IOException {
        User already = userFileDAO.createUser("user4");
        User actual = userFileDAO.createUser("user4");
        assertNull(actual);
    }

    @Test
    public void testGetUsers() throws IOException{
        List<User> users = userFileDAO.getUsers();
        assertEquals(users.size(), testUsers.length);
        for(int i=0; i<testUsers.length; i++){
            assertEquals(users.get(i), testUsers[i]);
        }
    }
    @Test
    public void testSearchusers() throws IOException{
        String searchString = "u";
        User[] actualUsers = userFileDAO.searchUser(searchString);
        assertEquals(testUsers[0], actualUsers[0]);
        assertEquals(testUsers[1], actualUsers[1]);
    }

    @Test
    public void testSearchusersNull() throws IOException{
        String searchString = "bweh";

        User[] actualusers = userFileDAO.searchUser(searchString);
        int expectedLength = 0;

        assertEquals(actualusers.length,expectedLength);
    }

    @Test
    public void testUpdateusers_success() throws IOException{
        User updateduser = new User("user2",null,null);
        User result = userFileDAO.updateUser(updateduser);
        assertEquals(updateduser,result);
    }

    @Test
    public void testUpdateusers_NonExistent() throws IOException{
        User nonExistentuser = new User("user10", null,null);
        User result = userFileDAO.updateUser(nonExistentuser);
        assertNull(result);
    }
}

