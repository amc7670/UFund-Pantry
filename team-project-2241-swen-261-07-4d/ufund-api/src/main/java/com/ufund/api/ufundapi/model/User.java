package com.ufund.api.ufundapi.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

public class User {
    @JsonProperty("userName") String userName;
    @JsonProperty("basket") List<Integer> basket;
    @JsonProperty("previousBasket") List<String> prevBasket;

    public User(@JsonProperty("userName") String userName, 
                @JsonProperty("basket") List<Integer> basket, 
                @JsonProperty("previousBasket") List<String> prevBasket){
        this.userName=userName;
        this.basket = basket;
        this.prevBasket = prevBasket;
    }
    
    /**
     * Gets the username of the user
     * @return The username of the user
     */
    public String getUserName(){return userName;}

    /**
     * Sets the username of the user
     * @return The username of the user
     */
    public void setUserName(String userName){
        this.userName = userName;
    }

    /**
     * Sets the previous basket of the user
     * @param The new previous basket
     */
    public void setPrevBasket(List<String> newPrev){
        for(String name : newPrev) {
            prevBasket.add(name);
        }
    }

    /**
     * Gets the basket of the user
     * @return The basket of the user
     */
    public List<Integer> getBasket() {
        return basket;
    }

    /**
     * Gets the previous basket of the user
     * @return The prevBasket of the user
     */
    public List<String> getPrevBasket() {
        return prevBasket;
    }

    /**
     * Adds the need to the basket
     * @param id the id of the need
     * @return the basket with the need added
     */
    public boolean addNeedToBasket(int id){
        if(!basket.contains(id)){
            return basket.add(id);
        }else{
            return false;
        }
    }

    /**
     * Adds the need to the previous basket
     * @param name the name of the need
     * @return the basket with the need added
     */
    public boolean addNeedToPrevBasket(String name){
        if(!prevBasket.contains(name)){
            return prevBasket.add(name);
        } else {
            return false;
        }
    }

    /**
     * Removes the need from the basket
     * @param id the id of the need to be deleted
     * @return true if the need was deleted, false if the need was not deleted
     */
    public boolean removeNeedFromBasket(Integer id) {
        return basket.remove(id);
    }

    /**
     * Empties out the basket
     * @return the basket with the need added
     */
    public boolean checkout(){
        if(basket.isEmpty()) {
            return false;
        } else {
            basket = new ArrayList<>();
            return true;
        }
    }
}
