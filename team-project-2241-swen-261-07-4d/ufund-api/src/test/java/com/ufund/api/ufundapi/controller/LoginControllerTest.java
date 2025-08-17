package com.ufund.api.ufundapi.controller;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockitoSession;
import static org.mockito.Mockito.when;

import java.io.IOException;

import javax.servlet.http.HttpSession;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.ufund.api.ufundapi.controller.LoginController;
import com.ufund.api.ufundapi.model.AuthService;
import com.ufund.api.ufundapi.persistence.UserFileDAO;

public class LoginControllerTest{
    private LoginController loginController;
    private AuthService mockAuthService;
    //private UserFileDAO mockUserFileDAO;

    @BeforeEach
    public void setup(){
        mockAuthService = mock(AuthService.class);
        loginController = new LoginController(mockAuthService);
    }

    /**
     * Tests login()
     */
    @Test
    public void testLogin() throws IOException{
        String name="user2";
        HttpSession mockSession = mock(HttpSession.class);

        ResponseEntity<LoginResponse> response = loginController.login(name, mockSession);

        assertEquals(HttpStatus.OK,response.getStatusCode());
    }
}

