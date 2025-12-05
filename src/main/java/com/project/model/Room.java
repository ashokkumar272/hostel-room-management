package com.project.model;

public class Room {
    public int roomNo;
    public String type;
    public double price;
    public boolean available;

    public Room(int roomNo, String type, double price, boolean available){
        this.roomNo = roomNo;
        this.type = type;
        this.price = price;
        this.available = available;
    }


}
