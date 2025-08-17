package com.ufund.api.ufundapi.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.servlet.function.ServerResponse;

import com.ufund.api.ufundapi.model.AuthService;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.User;
import com.ufund.api.ufundapi.persistence.CupboardDAO;
import com.ufund.api.ufundapi.persistence.UserFileDAO;

public class BasketControllerTest {
    private UserFileDAO mockUserFileDAO;
    private CupboardDAO mockCupboardDAO;
    private AuthService mockAuthService;
    private BasketController basketController;
    private User user;
    private User mockUser;
    private Need mockNeed;
    private Need need;

    @BeforeEach
    public void setup(){
        mockUserFileDAO = mock(UserFileDAO.class);
        mockCupboardDAO = mock(CupboardDAO.class);
        mockAuthService = mock(AuthService.class);
        user = new User("user27",new ArrayList<>(), new ArrayList<>());
        need = new Need(5, "candy", 12, 8, "food");
        mockUser = mock(User.class);
        mockNeed = mock(Need.class);
        basketController = new BasketController(mockUserFileDAO, mockCupboardDAO, mockAuthService);
    }

    @Test
    public void testGetBasketSuccess() throws IOException{
        HttpSession mockSession = mock(HttpSession.class);
        final String sessionId = "my-session";
        when(mockSession.getId()).thenReturn(sessionId);
        when(mockAuthService.findUser(sessionId)).thenReturn(user);
        when(mockCupboardDAO.getNeed(5)).thenReturn(need);
        user.addNeedToBasket(5);
        ResponseEntity<List<Need>> response = basketController.getBasket(mockSession);
        Assertions.assertAll(
            ()->assertEquals(HttpStatus.OK,response.getStatusCode()),
            ()->assertEquals(need, response.getBody().get(0))
        );
    }


    @Test
    public void testGetPrevBasket() throws IOException{
        HttpSession mockSession = mock(HttpSession.class);
        final String sessionId = "my-session";
        when(mockSession.getId()).thenReturn(sessionId);
        when(mockAuthService.findUser(sessionId)).thenReturn(user);
        //when(mockCupboardDAO.getNeed(5)).thenReturn(need);
        user.addNeedToPrevBasket("candy");
        ResponseEntity<List<String>> response = basketController.getPrevBasket(mockSession);
        List<String> list = new ArrayList<>();
        list.add(need.getName());
        Assertions.assertAll(
            ()->assertEquals(HttpStatus.OK, response.getStatusCode()),
            ()->assertEquals(list, response.getBody())
        );
    }

    @Test
    public void testAddNeedToBasketSuccess(){
        HttpSession mockSession = mock(HttpSession.class);
        final String sessionId = "my-session";
        when(mockSession.getId()).thenReturn(sessionId);
        when(mockAuthService.findUser(sessionId)).thenReturn(user);
        ResponseEntity<ServerResponse> response = basketController.addNeedToBasket(need, mockSession);
        Assertions.assertAll(
            ()->assertEquals(HttpStatus.OK, response.getStatusCode())
        );
    }

    @Test
    public void testAddNeedToBasketEmpty(){
        user = mock(User.class);
        HttpSession mockSession = mock(HttpSession.class);
        final String sessionId = "my-session";
        when(mockSession.getId()).thenReturn(sessionId);
        when(mockAuthService.findUser(sessionId)).thenReturn(user);
        when(user.addNeedToBasket(need.getID())).thenReturn(false);
        ResponseEntity<ServerResponse> response = basketController.addNeedToBasket(need, mockSession);
        Assertions.assertAll(
            ()->assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode())
        );
    }

    @Test
    public void testAddNeedIOException() throws IOException{
        HttpSession mockSession = mock(HttpSession.class);
        final String sessionId = "my-session";
        when(mockUser.getUserName()).thenReturn("user27");
        when(mockNeed.getName()).thenReturn("candy");
        when(mockNeed.getID()).thenReturn(5);
        when(mockUser.addNeedToBasket(5)).thenReturn(true);
        when(mockSession.getId()).thenReturn(sessionId);
        when(mockAuthService.findUser(sessionId)).thenReturn(mockUser);
        when(mockUserFileDAO.updateUser(mockUser)).thenThrow(IOException.class);
        ResponseEntity<ServerResponse> response = basketController.addNeedToBasket(need, mockSession);
        Assertions.assertAll(
            ()->assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode())

        );
    }

    @Test
    public void testRemoveNeedFromBasket(){
        HttpSession mockSession = mock(HttpSession.class);
        final String sessionId = "my-session";
        when(mockSession.getId()).thenReturn(sessionId);
        when(mockAuthService.findUser(sessionId)).thenReturn(user);
        user.addNeedToBasket(need.getID());
        ResponseEntity<String> response = basketController.remNeedFromBasket(need.getID(), mockSession);
        Assertions.assertAll(
            ()->assertEquals(HttpStatus.OK, response.getStatusCode()),
            ()->assertEquals("Success", response.getBody())
        );
    }

    @Test
    public void testRemoveNeedFromBasketUnsuccessful(){
        user = mock(User.class);
        HttpSession mockSession = mock(HttpSession.class);
        final String sessionId = "my-session";
        when(mockSession.getId()).thenReturn(sessionId);
        when(mockAuthService.findUser(sessionId)).thenReturn(user);
        when(user.removeNeedFromBasket(need.getID())).thenReturn(false);
        ResponseEntity<String> response = basketController.remNeedFromBasket(need.getID(), mockSession);
        Assertions.assertAll(
            ()->assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode())
        );
    }


    @Test
    public void testRemoveNeedIOException() throws IOException{
        HttpSession mockSession = mock(HttpSession.class);
        final String sessionId = "my-session";
        when(mockAuthService.findUser(sessionId)).thenReturn(mockUser);
        when(mockUser.getUserName()).thenReturn("user27");
        when(mockUser.removeNeedFromBasket(5)).thenReturn(true);
        when(mockSession.getId()).thenReturn(sessionId);
        when(mockUserFileDAO.updateUser(mockUser)).thenThrow(IOException.class);
        ResponseEntity<String> response = basketController.remNeedFromBasket(5, mockSession);
        Assertions.assertAll(
            ()->assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode())

        );
    }

    @Test
    public void testCheckoutFromBasket() throws IOException{
        HttpSession mockSession = mock(HttpSession.class);
        final String sessionId = "my-session";
        when(mockSession.getId()).thenReturn(sessionId);
        when(mockAuthService.findUser(sessionId)).thenReturn(user);
        List<Need> list = new ArrayList<>();
        list.add(mockNeed);
        when(mockCupboardDAO.getNeeds()).thenReturn(list);
        when(mockCupboardDAO.getNeed(5)).thenReturn(mockNeed);

        when(mockCupboardDAO.deleteNeed(need.getID())).thenReturn(true);
        user.addNeedToBasket(need.getID());
        ResponseEntity<String> response = basketController.checkoutFromBasket(mockSession);
        Assertions.assertAll(
            ()->assertEquals(HttpStatus.OK, response.getStatusCode()),
            ()->verify(mockCupboardDAO).deleteNeed(need.getID())

        );
    }

    @Test
    public void testCheckoutUnsuccessful() throws IOException{
        user = mock(User.class);
        HttpSession mockSession = mock(HttpSession.class);
        final String sessionId = "my-session";
        when(mockSession.getId()).thenReturn(sessionId);
        when(mockAuthService.findUser(sessionId)).thenReturn(user);
        when(mockCupboardDAO.deleteNeed(need.getID())).thenReturn(false);
        ResponseEntity<String> response = basketController.checkoutFromBasket(mockSession);
        Assertions.assertAll(
            ()->assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode())
        );
    }

    @Test
    public void testCheckoutIOException() throws IOException{
        HttpSession mockSession = mock(HttpSession.class);
        final String sessionId = "my-session";
        when(mockAuthService.findUser(sessionId)).thenReturn(mockUser);
        when(mockUser.getUserName()).thenReturn("user27");
        when(mockUser.checkout()).thenReturn(true);
        when(mockSession.getId()).thenReturn(sessionId);
        when(mockNeed.getID()).thenReturn(5);
        when(mockUserFileDAO.updateUser(mockUser)).thenThrow(IOException.class);
        ResponseEntity<String> response = basketController.checkoutFromBasket(mockSession);
        Assertions.assertAll(
            ()->assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode())

        );
    }

}
