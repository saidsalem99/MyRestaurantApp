package com.example.myrestaurantapp;



import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.example.myrestaurantapp.Dish;
import com.example.myrestaurantapp.User;
import com.example.myrestaurantapp.Order;

@Database(entities = {Dish.class, User.class, Order.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract DishDao dishDao();
    public abstract UserDao userDao();
    public abstract OrderDao orderDao();
}
