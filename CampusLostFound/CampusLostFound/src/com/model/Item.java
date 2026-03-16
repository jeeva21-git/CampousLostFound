package com.model;

public class Item {

    private int itemId;
    private String itemName;
    private String description;
    private String location;
    private String status;
    private int userId;

    public Item(){}

    public Item(String itemName, String description, String location, String status, int userId) {
        this.itemName = itemName;
        this.description = description;
        this.location = location;
        this.status = status;
        this.userId = userId;
    }

    public int getItemId() { return itemId; }

    public void setItemId(int itemId) { this.itemId = itemId; }

    public String getItemName() { return itemName; }

    public void setItemName(String itemName) { this.itemName = itemName; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }

    public void setLocation(String location) { this.location = location; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public int getUserId() { return userId; }

    public void setUserId(int userId) { this.userId = userId; }
}