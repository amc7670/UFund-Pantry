package com.ufund.api.ufundapi.persistence;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@Component
public class UserFileDAO{
    Map<String, User> users;// = new TreeMap<>(); //map of the users
    private ObjectMapper objectMapper;  // Provides conversion between User
    private String fileName;
    
    /**
     * Creates a User File Data Access Object
     *
     * @param filename Filename to read from and write to
     * @param objectMapper Provides JSON Object to/from Java Object serialization and deserialization
     *
     * @throws IOException when file cannot be accessed or read from
     */
    public UserFileDAO(@Value("${User.file}") String filename, ObjectMapper objectMapper) throws IOException{
        this.fileName=filename;
        this.objectMapper=objectMapper;
        load();
    }

    /**
     * Generates an array of {@linkplain User users} from the tree map
     *
     * @return  The array of {@link User users}, may be empty
     */
    private User[] getUserArray(){return getUserArray(null);}

    /**
     * Generates an array of {@linkplain User users} from the tree map for any
     * {@linkplain User users} that contains the text specified by containsText
     * <br>
     * If containsText is null, the array contains all of the {@linkplain User users}
     * in the tree map
     *
     * @return  The array of {@link User users}, may be empty
     */
    private User[] getUserArray(String containsText){
        ArrayList<User> userArrayList= new ArrayList<>();
        for(User user:users.values()){
            if (containsText == null ||user.getUserName().contains(containsText)) {
                userArrayList.add(user);
            }
        }
        User[] userArray = new User[userArrayList.size()];
        userArrayList.toArray(userArray);
        return userArray;
    }

    /**
     * Loads {@linkplain User users} from the JSON file into the map
     * <br>
     * Also sets next id to one more than the greatest id found in the file
     *
     * @return true if the file was read successfully
     *
     * @throws IOException when file cannot be accessed or read from
     */
    private boolean load() throws IOException {
        users = new TreeMap<>();
        User[] usersArray = objectMapper.readValue(new File(fileName), User[].class);
        for (User user : usersArray) {
            users.put(user.getUserName(), user);
        }

        return true;
    }

    /**
     * Saves the {@linkplain User users} from the map into the file as an array of JSON objects
     *
     * @return true if the {@link User users} were written successfully
     *
     * @throws IOException when file cannot be accessed or written to
     */
    private boolean save() throws IOException {
        User[] usersArray =getUserArray();
        objectMapper.writeValue(new File(fileName),usersArray);
        return true;
    }

    /**
     * Makes a list of users from the map
     *
     * @return a list of users
     */
    private List<User> getUsersList(){
        List<User> userArrayList = new ArrayList<>(users.values());
        return userArrayList;
    }

    /**
     * Gets the list of users
     *
     * @return the list of users
     */
    public List<User> getUsers() throws IOException {
        return getUsersList();
    }

    /**
     * Searches for users according to a given text
     *
     * @return the list of matching users
     */
    public User[] searchUser(String containsText) throws IOException {
        return getUserArray(containsText);
    }

    /**
     * @param userName The userName of the {@link User user} to get
     * <p>
     * Checks if the user is in the list and returns the user if it does, if the user
     * does not exist then it returns NULL
     *
     * @return the user if it exists or NULL if the user does not exist
     * @throws IOException
     */
    public User getUser(String userName) {
        if(users.containsKey(userName)){
            return users.get(userName);
        }
        else{
            return null;
        }
    }

    /**
     * Creates a {@linkplain User user} with the provided user object
     *
     * @return ResponseEntity with created {@link User user} object and HTTP status of CREATED<br>
     * ResponseEntity with HTTP status of CONFLICT if {@link User user} object already exists<br>
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    public User createUser(String userName) throws IOException {
        User user = new User(userName, new ArrayList<>(),new ArrayList<>());
        if (searchUser(user.getUserName()).length == 0){
            users.put(user.getUserName(),user);
            save();//added
            return user;
        }
        else {
            return null;
        }
    }

    /**
     * Updates the specified user in the storage.
     *
     * <p>Checks if the user with the given ID exists in the current storage.
     * If it does, the method updates the user and saves the changes. If the user does not
     * exist, the method returns null.</p>
     *
     * @param user The {@link User} object containing the updated information.
     *             Must not be null and must have a valid ID.
     * @return The updated {@link User} object if the update was successful,
     *         or null if the user does not exist.
     * @throws IOException If an error occurs while saving the updated user.
     */
    public User updateUser(User user) throws IOException {
        if (!users.containsKey(user.getUserName()))
            return null;  // user does not exist
        users.put(user.getUserName(),user);
        save(); //added
        return user;
    }
}
