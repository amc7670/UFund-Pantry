package com.ufund.api.ufundapi.persistence;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.ufund.api.ufundapi.model.Need;

/**
 * Implements the functionality for JSON file-based peristance for Needs
 */
@Component
public class CupboardFileDAO implements CupboardDAO {
    Map<Integer,Need> needs;// = new TreeMap<>(); //map of the needs
    private static int nextID; //makes the next id when need is created
    private ObjectMapper objectMapper;  // Provides conversion between Need

    private String fileName;

    /**
     * Creates a Need File Data Access Object
     *
     * @param filename Filename to read from and write to
     * @param objectMapper Provides JSON Object to/from Java Object serialization and deserialization
     *
     * @throws IOException when file cannot be accessed or read from
     */
    public CupboardFileDAO(@Value("${needs.file}") String filename, ObjectMapper objectMapper) throws IOException{
        this.fileName=filename;
        this.objectMapper=objectMapper;
        load();
    }
    
    /**
     * Generates an array of {@linkplain Need needs} from the tree map
     *
     * @return  The array of {@link Need needs}, may be empty
     */
    private Need[] getNeedsArray(){return getNeedsArray(null);}

    /**
     * Generates an array of {@linkplain Need needs} from the tree map for any
     * {@linkplain Need needs} that contains the text specified by containsText
     * <br>
     * If containsText is null, the array contains all of the {@linkplain Need needs}
     * in the tree map
     *
     * @return  The array of {@link Need needs}, may be empty
     */
    private Need[] getNeedsArray(String containsText){
        ArrayList<Need>needArrayList= new ArrayList<>();
        for(Need need:needs.values()){
            if (containsText == null ||need.getName().toLowerCase().contains(containsText)) {
                needArrayList.add(need);
            }
        }
        Need[] needArray = new Need[needArrayList.size()];
        needArrayList.toArray(needArray);
        return needArray;
    }

    /**
     * Loads {@linkplain Need needs} from the JSON file into the map
     * <br>
     * Also sets next id to one more than the greatest id found in the file
     *
     * @return true if the file was read successfully
     *
     * @throws IOException when file cannot be accessed or read from
     */
    private boolean load() throws IOException {
        needs = new TreeMap<>();
        nextID = 0;
        Need[] needsArray = objectMapper.readValue(new File(fileName), Need[].class);
        for (Need need : needsArray) {
            needs.put(need.getID(), need);
            if (nextID < need.getID()) {
                nextID = need.getID();
            }
        }
        ++nextID;
        return true;
    }
    
    /**
     * Saves the {@linkplain Need needs} from the map into the file as an array of JSON objects
     *
     * @return true if the {@link Need needs} were written successfully
     *
     * @throws IOException when file cannot be accessed or written to
     */
    private boolean save() throws IOException {
        Need[] needsArray =getNeedsArray();
        objectMapper.writeValue(new File(fileName),needsArray);
        return true;
    }

    /**
     * Makes the next id for a new Need
     */
    private static int nextId(){
        int id = nextID;
        ++nextID;
        return id;
    }

    /**
     * Makes a list of needs from the map
     *
     * @return a list of needs
     */
    private List<Need> getNeedsList(){
       List<Need> needArrayList = new ArrayList<>(needs.values());
       Collections.sort(needArrayList, new Comparator<Need>() {

        @Override
        public int compare(Need o1, Need o2) {
            return o1.getCost() - o2.getCost();
        }});

        //Collections.reverse(needArrayList);
        return needArrayList;
    }

    /**
     * Gets the list of needs
     *
     * @return the list of needs
     */
    @Override
    public List<Need> getNeeds() throws IOException {
        return getNeedsList();
    }

    /**
     * Searches for needs according to a given text
     *
     * @return the list of matching needs
     */
    @Override
    public Need[] searchNeed(String containsText) throws IOException {
        String lowerCaseText = containsText.toLowerCase();
        return getNeedsArray(lowerCaseText);
    }

    /**
     * @param id The id of the {@link Need need} to get
     * <p>
     * Checks if the need is in the list and returns the need if it does, if the need
     * does not exist then it returns NULL
     *
     * @return the need if it exists or NULL if the need does not exist
     * @throws IOException
     */
    @Override
    public Need getNeed(int id) {
        if(needs.containsKey(id)){
            return needs.get(id);
        }
        else{
            return null;
        }
    }

    /**
     * Creates a {@linkplain Need need} with the provided need object
     * 
     * @param need - The {@link Need need} to create
     * 
     * @return ResponseEntity with created {@link Need need} object and HTTP status of CREATED<br>
     * ResponseEntity with HTTP status of CONFLICT if {@link Need need} object already exists<br>
     * ResponseEntity with HTTP status of INTERNAL_SERVER_ERROR otherwise
     */
    @Override
    public Need createNeed(int id, String name, int cost, int quantity, String type) throws IOException {
        Need need = new Need(nextId(), name, cost, quantity, type);
        if (searchNeed(need.getName()).length == 0){
            needs.put(need.getID(),need);
            save();//added
            return need;
        }
        else {
            return null;
        }
        
    }

    /**
     * Updates the specified need in the storage.
     *
     * <p>Checks if the need with the given ID exists in the current storage.
     * If it does, the method updates the need and saves the changes. If the need does not
     * exist, the method returns null.</p>
     *
     * @param need The {@link Need} object containing the updated information.
     *             Must not be null and must have a valid ID.
     * @return The updated {@link Need} object if the update was successful,
     *         or null if the need does not exist.
     * @throws IOException If an error occurs while saving the updated need.
     */
    @Override
    public Need updateNeed(Need need) throws IOException {
        if (!needs.containsKey(need.getID()))
            return null;  // need does not exist
        needs.put(need.getID(),need);
        save(); //added
        return need;
    }

    /**
     *
     * @param id The ID of the {@link Need need}
     *
     * Checks if the need is in the list and if it is then it gets removed from the list.
     *
     * @return true if the need exists and was deleted, false if the need does not exist
     * @throws IOException
     */
    @Override
    public boolean deleteNeed(int id) throws IOException {
        if(needs.containsKey(id)){
            needs.remove(id);
            return save();
        }
        else{
            return false;
        }
    }
}