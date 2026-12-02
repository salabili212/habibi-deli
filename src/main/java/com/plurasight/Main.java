package com.plurasight;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Drink drink = new Drink();
        drink.addDrink(DrinkFlavor.PEPSI,Size.LARGE);
        //System.out.println(drink.drinkDetails());

        Chips chips = new Chips();
        chips.addChips(ChipFlavor.BBQ);
        //System.out.println(chips.chipDetails());

        Order order = new Order();
        order.addItem(drink);
        order.addItem(chips);
        order.addItem(drink);
        order.addItem(chips);
        order.addItem(chips);
//        ArrayList<Item> items = new ArrayList<>()
        System.out.println(order.displayOrderDetails() + "\nTotal: $" + order.orderTotalPrice());




    }
}
