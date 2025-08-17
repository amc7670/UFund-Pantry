package com.ufund.api.ufundapi.model;

import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

import com.ufund.api.ufundapi.persistence.UserFileDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    //map of session IDs and users
    Map<String, User> usersMap = new TreeMap<>();

    UserFileDAO userFileDAO;
    @Autowired
    public AuthService(UserFileDAO userFileDAO) {
        this.userFileDAO = userFileDAO;
    }

    /**
     * Creates the user if the current user does not exist, then adds the user to the map
     * @param username the users username
     * @param sessionID the users current sessionID
     * @throws IOException
     */
    public void login(String username, String sessionID) throws IOException {
        if(userFileDAO.getUser(username) == null) {
            userFileDAO.createUser(username);
        }
        usersMap.put(sessionID, userFileDAO.getUser(username));
    }

    /**
     * Gets the use based on session id
     * @param sessionID the current session ID
     * @return the user connected to the session id
     */
    public User findUser(String sessionID)
    {
        return usersMap.get(sessionID);
    }


}
