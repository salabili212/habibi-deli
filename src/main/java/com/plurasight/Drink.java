package com.plurasight;

import java.math.BigDecimal;

public class Drink extends Item {
    private Size size;
    private DrinkFlavor flavor;
    private BigDecimal price = BigDecimal.ZERO;


    public void addDrink(DrinkFlavor drinkFlavor, Size drinkSize){
        this.size = drinkSize;
        this.flavor = drinkFlavor;
        // The drink price depends on the size. All flavors cost the same for that size.
        switch (drinkSize){
            case LARGE -> addPrice(3);
            case MEDIUM -> addPrice(2.50);
            case SMALL -> addPrice(2);
        }
    }

    @Override
    void addPrice(double price){
        BigDecimal doublPriceToBigDecimalType = BigDecimal.valueOf(price);
        this.price = doublPriceToBigDecimalType;

    }
    @Override
    BigDecimal getPrice(){
        return this.price;
    }

    public String drinkDetails(){
        String details = this.size + " " + this.flavor + "  ....  $"+ this.price.setScale(2);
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
