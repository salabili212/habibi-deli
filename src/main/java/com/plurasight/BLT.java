package com.plurasight;

public class BLT extends Sandwich{
    public BLT() {
        setSize(Size.MEDIUM);
        chooseBread(Bread.white);
        addMeat(Meat.bacon, false);
        addCheese(Cheese.cheddar, false);
        addRegularToppings(RegularTopping.lettuce);
        addRegularToppings(RegularTopping.tomatoes);
        addSauce(Sauce.ranch);
        setToasted(true);
    }
}
