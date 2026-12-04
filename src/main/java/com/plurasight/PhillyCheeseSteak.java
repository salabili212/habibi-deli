package com.plurasight;

public class PhillyCheeseSteak extends Sandwich {

    public PhillyCheeseSteak() {
        setSize(Size.MEDIUM);
        chooseBread(Bread.white);
        addMeat(Meat.steak, false);
        addCheese(Cheese.american, false);
        addRegularToppings(RegularTopping.peppers);
        addSauce(Sauce.mayo);
        setToasted(true);
    }


}