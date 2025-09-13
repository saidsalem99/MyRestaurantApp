package com.example.myrestaurantapp;


import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "dishes")
public class Dish {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @NonNull
    public String name;

    public String description;
    public String category;
    public double price;
    public String imageUrl;




        public Dish(String name, String description, double price, String imageUrl) {
            this.name = name;
            this.description = description;
            this.price = price;
            this.imageUrl = imageUrl;
        }
    }

