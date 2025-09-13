package com.example.myrestaurantapp;

import java.util.AbstractCollection;
import java.util.List;

public class MenuAdapter {

    private List<Dish> dishListFull;
    private AbstractCollection<Object> dishList;




    public void filter(String text) {
        dishList.clear();
        if(text.isEmpty()){
            dishList.addAll(dishListFull);
        } else {
            text = text.toLowerCase();
            for(Dish dish: dishListFull){
                if(dish.name.toLowerCase().contains(text)){
                    dishList.add(dish);
                }
            }
        }
        notifyDataSetChanged();
    }

    private void notifyDataSetChanged() {
    }

}
