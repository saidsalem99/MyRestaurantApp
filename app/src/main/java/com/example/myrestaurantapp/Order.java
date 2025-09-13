package com.example.myrestaurantapp;



import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "orders")
public class Order {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public int userId;
    public String date;
    public String status;
    public String dishList;


}
