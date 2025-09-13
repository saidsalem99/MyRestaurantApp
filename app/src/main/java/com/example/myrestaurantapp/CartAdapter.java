package com.example.myrestaurantapp;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.myrestaurantapp.R;
import com.example.myrestaurantapp.Dish;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    private List<Dish> cartList;
    private Context context;

    public CartAdapter(Context context, List<Dish> cartList) {
        this.context = context;
        this.cartList = cartList;
    }

    public CartAdapter(CartActivity activity, List<com.example.myrestaurantapp.Dish> items) {

    }

    @NonNull
    @Override
    public CartAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartAdapter.ViewHolder holder, int position) {
        Dish dish = cartList.get(position);
        holder.name.setText(dish.name);
        holder.price.setText("$" + dish.price);
        Glide.with(context).load(dish.imageUrl).placeholder(R.drawable.placeholder_image).into(holder.image);
//المكتبة لا تعمل على جهازي و بعد التاكد من الكود
        holder.removeBtn.setOnClickListener(v -> {
            cartList.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, cartList.size());
        });
    }

    @Override
    public int getItemCount() {
        return cartList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name, price;
        Button removeBtn;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.cartDishImage);
            name = itemView.findViewById(R.id.cartDishName);
            price = itemView.findViewById(R.id.cartDishPrice);
            removeBtn = itemView.findViewById(R.id.removeBtn);
        }
    }
}