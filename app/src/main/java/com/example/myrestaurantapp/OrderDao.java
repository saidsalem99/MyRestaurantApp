package com.example.myrestaurantapp;


import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.example.myrestaurantapp.Order;
import java.util.List;

@Dao
public interface OrderDao {
    @Insert
    void insert(Order order);

    @Query("SELECT * FROM orders WHERE userId = :userId")
    List<Order> getOrdersByUser(int userId);
}
