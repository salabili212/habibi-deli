package com.plurasight;

import java.math.BigDecimal;

public class Drink extends Item {
    Size size;
    DrinkFlavor flavor;
    BigDecimal price;


    public void addDrink(DrinkFlavor drinkFlavor, Size drinkSize){
        this.size = drinkSize;
        this.flavor = drinkFlavor;
        switch (drinkSize){
            case LARGE -> addPrice(3);
            case MEDIUM -> addPrice(2.50);
            case SMALL -> addPrice(2);
        }
    }

    @Override
    void addPrice(double price){
        BigDecimal convertPriceToBigDecimalType = BigDecimal.valueOf(price);
        this.price = convertPriceToBigDecimalType;

    }
    @Override
    BigDecimal getPrice(){
        return this.price;
    }

    public String drinkDetails(){
        String details = null;
        details = this.size + " " + this.flavor + "  ....  $"+ this.price;
        return details;
    }

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public DrinkFlavor getFlavor() {
        return flavor;
    }

    public void setFlavor(DrinkFlavor flavor) {
        this.flavor = flavor;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
