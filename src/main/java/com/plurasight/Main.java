package com.plurasight;

public class Main {
    public static void main(String[] args) {

        Drink drink = new Drink();
        drink.addDrink(DrinkFlavor.PEPSI,Size.LARGE);
        System.out.println(drink.drinkDetails());

        Chips chips = new Chips();
        chips.addChips(ChipFlavor.BBQ);
        System.out.println(chips.chipDetails());




    }
}
