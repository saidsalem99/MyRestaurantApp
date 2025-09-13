package com.example.myrestaurantapp;


import static com.example.myrestaurantapp.R.id.*;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;


import com.example.myrestaurantapp.R;
import com.example.myrestaurantapp.DishAdapter;
import com.example.myrestaurantapp.AppDatabase;
import com.example.myrestaurantapp.Dish;
import com.example.myrestaurantapp.SessionManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.List;

public class MenuActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private DishAdapter adapter;
    private AppDatabase db;
    private SessionManager session;
    private BottomNavigationView bottomNav;

    @SuppressLint("NonConstantResourceId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        recyclerView = findViewById(R.id.recyclerView);
        bottomNav = findViewById(R.id.bottomNavigationView);

        session = new SessionManager(this);
        db = Room.databaseBuilder(getApplicationContext(),
                AppDatabase.class, "restaurant-db").allowMainThreadQueries().build();

        loadDishes();
 /////////////////////////////////////////////////////////////////
        bottomNav.setOnItemSelectedListener(item -> {
            switch (item.getItemId()) {
                case R.id.menu_tab:

                    return true;
                case R.id.orders_tab:
                    Toast.makeText(this, "Go to Orders", Toast.LENGTH_SHORT).show();
                    return true;
                case R.id.profile_tab:
                    Toast.makeText(this, "Go to Profile", Toast.LENGTH_SHORT).show();
                    return true;
            }
            return false;
        });
    }

    private void loadDishes() {
        List<Dish> dishes = db.dishDao().getAllDishes();
        adapter = new DishAdapter(this, dishes, dish -> {
            Toast.makeText(MenuActivity.this, dish.name + " added to cart", Toast.LENGTH_SHORT).show();

        });
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

}
