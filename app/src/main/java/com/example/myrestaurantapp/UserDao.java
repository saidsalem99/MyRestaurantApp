package com.example.myrestaurantapp;



import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.example.myrestaurantapp.User;

@Dao
public interface UserDao {
    @Insert
    void insert(User user);

    @Query("SELECT * FROM users WHERE email = :email AND password = :password")
    User login(String email, String password);

    com.example.myrestaurantapp.User loginById(int userId);

    void update(Object currentUser);
}