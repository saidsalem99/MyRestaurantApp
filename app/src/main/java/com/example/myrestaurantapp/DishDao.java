package com.example.myrestaurantapp;


import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface DishDao<Dish> {
    @Insert
    void insert(Dish dish);

    @Query("SELECT * FROM dishes WHERE category = :category")
    List<Dish> getDishesByCategory(String category);

    @Query("SELECT * FROM dishes")
    List<com.example.myrestaurantapp.Dish> getAllDishes();
}
