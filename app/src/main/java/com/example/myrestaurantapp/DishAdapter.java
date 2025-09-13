package com.example.myrestaurantapp;



import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.VolumeShaper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myrestaurantapp.R;
import com.example.myrestaurantapp.Dish;

import java.util.List;
import java.util.Locale;

public class DishAdapter extends RecyclerView.Adapter<DishAdapter.ViewHolder> {

    private List<Dish> dishList;
    private Context context;
    private OnDishClickListener listener;

    public interface OnDishClickListener {
        void onAddToCart(Dish dish);
    }

    public DishAdapter(Context context, List<Dish> dishList, OnDishClickListener listener) {
        this.context = context;
        this.dishList = dishList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_dish, parent, false);
        return new ViewHolder(view);
    }



    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Dish dish = dishList.get(position);

        holder.dishName.setText(dish.name);
        holder.dishDescription.setText(dish.description);
        holder.dishPrice.setText("$" + dish.price);


        Glide.with(holder.itemView.getContext())
                .load("placeholder_image.webp")
                .placeholder(R.drawable.placeholder_image)
                .into(holder.dishImage);//المكتبة لا تعمل على نسخة جهازي لهاذا السبب لا اعلم كيف اعرفها
    }

    @Override
    public int getItemCount() {
        return dishList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView dishImage;
        TextView dishName, dishDescription, dishPrice;
        Button addToCartBtn;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            dishImage = itemView.findViewById(R.id.dishImage);
            dishName = itemView.findViewById(R.id.dishName);
            dishDescription = itemView.findViewById(R.id.dishDescription);
            dishPrice = itemView.findViewById(R.id.dishPrice);
            addToCartBtn = itemView.findViewById(R.id.addToCartBtn);
        }
    }

    public void setLocale(String lang) {
        Locale locale = new Locale(lang);
        Locale.setDefault(locale);
        Configuration config = new Configuration();
        config.locale = locale;
        getResources().updateConfiguration(config, getResources().getDisplayMetrics());
    }

    private Resources getResources() {
        return null;
    }
}
