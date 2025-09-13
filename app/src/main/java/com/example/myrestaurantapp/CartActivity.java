package com.example.myrestaurantapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;

import com.example.myrestaurantapp.R;
import com.example.myrestaurantapp.CartAdapter;
import com.example.myrestaurantapp.AppDatabase;
import com.example.myrestaurantapp.Dish;
import com.example.myrestaurantapp.Order;
import com.example.myrestaurantapp.SessionManager;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class CartActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CartAdapter adapter;
    private Button placeOrderBtn;
    private AppDatabase db;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        recyclerView = findViewById(R.id.cartRecyclerView);
        placeOrderBtn = findViewById(R.id.placeOrderBtn);

        session = new SessionManager(this);
        db = Room.databaseBuilder(getApplicationContext(),
                AppDatabase.class, "restaurant-db").allowMainThreadQueries().build();

        loadCartItems();

        placeOrderBtn.setOnClickListener(v -> showConfirmDialog());
    }

    private void loadCartItems() {

        List<Dish> cartItems = db.dishDao().getAllDishes();
        adapter = new CartAdapter(this, cartItems);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    private void showConfirmDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Confirm Order")
                .setMessage("Are you sure you want to place this order?")
                .setPositiveButton("Yes", (dialog, which) -> placeOrder())
                .setNegativeButton("No", null)
                .show();
    }

    private void placeOrder() {
        int userId = session.getUserId();
        if (userId == -1) {
            Toast.makeText(this, "Please login first", Toast.LENGTH_SHORT).show();
            return;
        }

        Order order = new Order();
        order.userId = userId;
        order.date = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date());
        order.status = "Pending";
        order.dishList = "[]";

        db.orderDao().insert(order);
        Toast.makeText(this, "Order placed successfully", Toast.LENGTH_SHORT).show();
    }
}
