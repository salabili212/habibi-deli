package com.plurasight;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Order {
    private ArrayList<Item> items = new ArrayList<>();
    private BigDecimal orderTotalPrice = null;


    //Add new item to the order Sandwich,Chips, or Drink
    public void addItem(Item newItem){
        this.items.add(newItem);
    }

    //Get the total price of the Order
    public BigDecimal orderTotalPrice(){
        BigDecimal orderTotalPrice = BigDecimal.ZERO;
        for (Item item : this.items){
            orderTotalPrice = orderTotalPrice.add(item.getPrice());
        }
        return orderTotalPrice;
    }

    //Remove an item from the order
    public void removeItem(Item item){
        this.items.remove(item);
    }

    //Display the order details
    public String displayOrderDetails(){
        String details = "";
        for(Item item : items){
            if (item.getClass() == Chips.class){
                details += ((Chips) item).chipDetails() + "\n";
            }else if (item.getClass() == Drink.class){
                details += ((Drink) item).drinkDetails() + "\n";
            } else if (item.getClass() == Sandwich.class) {
                details += ((Sandwich) item).sandwichDetails() + "\n";
            }
        }
        return details;
    }


    public ArrayList<Item> getItems() {
        return items;
    }

    public void setItems(ArrayList<Item> items) {
        this.items = items;
    }

    public BigDecimal getOrderPrice() {
        return orderTotalPrice;
    }

    public void setOrderPrice(BigDecimal orderPrice) {
        this.orderTotalPrice = orderPrice;
    }
}
