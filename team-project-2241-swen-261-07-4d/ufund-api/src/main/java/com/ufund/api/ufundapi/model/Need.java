package com.ufund.api.ufundapi.model;

import java.util.logging.Logger;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a need
 */
public class Need {
    private static final Logger LOG = Logger.getLogger(Need.class.getName());
    //Package for private tests
    public static final String STRING_FORMAT = "Need [ID=%d, Name=%s, Cost=%d, Quantity=%d, Type=%s]";

    @JsonProperty("id") private int id;
    @JsonProperty("name") private String name;
    @JsonProperty("cost") private int cost;
    @JsonProperty("quantity") private int quantity;
    @JsonProperty("type") private String type;

    /**
     * Create a need with a name, cost, quantity, and type
     * @param id The id of the need
     * @param name The name of the need
     * @param cost The cost of the need
     * @param quantity The amount of the need
     * @param type The type of the need
     *
     * {@literal @}JsonProperty is used in serialization and deserialization
     * of the JSON object to the Java object in mapping the fields.  If a field
     * is not provided in the JSON object, the Java field gets the default Java
     * value, i.e. 0 for int
     */
    public Need(@JsonProperty("id") int id, @JsonProperty("name") String name, @JsonProperty("cost") int cost, @JsonProperty("quantity") int quantity, @JsonProperty("type") String type) {
        this.id = id;
        this.name = name;
        this.cost = cost;
        this.quantity = quantity;
        this.type = type;
    }

    /**
     * Gets the id of the need
     * @return The id of the need
     */
    public int getID(){return id;}

    /**
     * Sets the name of the need
     * @param id The ID of the need
     */
    public void setID(int id){this.id = id;}

    /**
     * Gets the name of the need
     * @return The name of the need
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the need
     * @param name The name of the need
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the cost of the need
     * @return The cost of the need
     */
    public int getCost() {
        return cost;
    }

    /**
     * Sets the cost of the need
     * @param cost The cost of the need
     */
    public void setCost(int cost) {
        this.cost = cost;
    }

    /**
     * Gets the quantity of the need
     * @return The quantity of the need
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of the need
     * @param quantity The quantity of the need
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Gets the type of the need
     * @return The type of the need
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the type of the need
     * @param type The type of the need
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return String.format(STRING_FORMAT,id,name,cost,quantity,type);
    }

    /**
     * Overrides the equals method to compare two Needs
     * @param obj The object to be compared with
     */
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Need) {
            Need other = (Need)obj;
            return (id == other.id)
                && (name.equalsIgnoreCase(other.name))
                && (cost == other.cost)
                && (quantity == other.quantity)
                && (type.equalsIgnoreCase(other.type));
        }
        else {
            return false;
        }
    }
}
