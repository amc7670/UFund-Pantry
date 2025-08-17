package com.ufund.api.ufundapi.controller;


import javax.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.ufund.api.ufundapi.model.AuthService;

import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

record LoginResponse(String username){}

@RestController
public class LoginController{
    private AuthService authService;
    /**
     * Creates a REST API controller to respond to requests
     * @param authService The {@link AuthService} uses UserFileDAO to perform CRUD operations
     */
    public LoginController(AuthService authService){
        this.authService=authService;
    }

    /**
     * Logs the user in with their username and session id
     * @param username the user's username
     * @param session the user's current session
     * @return a login response and httpstatus.ok if the login is successful
     * @throws IOException
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody String username, HttpSession session) throws IOException {
        authService.login(username, session.getId());
        return new ResponseEntity<>(new LoginResponse(username), HttpStatus.OK);
    }

}
