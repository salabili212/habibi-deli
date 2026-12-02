package com.plurasight;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Sandwich extends Item{
    Bread bread;
    Meat meat;
    Cheese cheese;
    Size size;
    BigDecimal price;
    Boolean extraMeat;
    Boolean extraCheese;
    ArrayList<Sides> side;
    ArrayList<Sauce> sauces;
    ArrayList<RegularTopping>  regularToppings;




    // Saves the bread choice and adds the base price for the sandwich size.
    public void choosBread(Bread bread){
        this.bread = bread;
        switch (size){
            case LARGE -> addPrice(8.50);
            case MEDIUM -> addPrice(7);
            case SMALL -> addPrice(5.50);
        }
    }

    // Saves the meat choice and adds the meat charge for the sandwich size.
    public void addMeat(Meat meat){
        this.meat = meat;
        switch (size){
            case LARGE -> addPrice(3);
            case MEDIUM -> addPrice(2);
            case SMALL -> addPrice(1);
        }
    }

    // Adds the extra meat charge once when requested.
    public void addExtraMeat(Boolean extra){
        if(!this.extraMeat) {
            if (extra) {
                switch (size) {
                    case LARGE -> addPrice(1.50);
                    case MEDIUM -> addPrice(1);
                    case SMALL -> addPrice(.50);
                }
                this.extraMeat = true;
            }
        }
    }

    // Saves the cheese choice and adds the cheese charge for the sandwich size.
    public void addCheese(Cheese cheese){
        this.cheese = cheese;
        switch (size){
            case LARGE -> addPrice(2.25);
            case MEDIUM -> addPrice(1.50);
            case SMALL -> addPrice(.75);
        }
    }

    // Adds the extra cheese charge once when requested.
    public void addExtraCheese(Boolean extra){
        if(!this.extraCheese) {
            if (extra) {
                switch (size) {
                    case LARGE -> addPrice(.90);
                    case MEDIUM -> addPrice(.60);
                    case SMALL -> addPrice(.30);
                }
                this.extraCheese = true;
            }
        }
    }

    // Adds each selected regular topping once. Regular toppings are included in the price.
    public void addRegularToppings(ArrayList<RegularTopping> regularToppings){
        for (RegularTopping regularToppingAddToSandwich: regularToppings){
            if (!this.regularToppings.contains(regularToppingAddToSandwich)){
                this.regularToppings.add(regularToppingAddToSandwich);
            }
        }
    }

    // Adds each selected sauce once. Sauces are included in the price.
    public void addSauce(ArrayList<Sauce> sauce){
        for (Sauce sauceAddToSandwich: sauce){
            if (!this.sauces.contains(sauceAddToSandwich)){
                this.sauces.add(sauceAddToSandwich);
            }
        }
    }


    //Todo:Ask the instructor can customer duplicate things on side.
    //Add on the side sauce others thing
    public void onSide(ArrayList<Sides> side){
        for(Sides s: side){
            if(!this.side.contains(s)) this.side.add(s);
        }
    }


    @Override
    void addPrice(double price){
        BigDecimal p = BigDecimal.valueOf(price);
        this.price = this.price.add(p);
    }

    //ToDo:Ask the professor
    // TODO:  if a sandwich can have more than one type of meat, like ham and bacon.
    // TODO:  if a sandwich can have more than one type of cheese, like cheddar and Swiss.
    // TODO:  if we need to show extra regular toppings, like extra lettuce, on the receipt even though they are free.

    public String sandwichDetails(){
        String details;
        details = this.size + " " + this.meat + " Sandwich ....$" + this.price + "\n";

        return details;
    }
    public Bread getBread() {
        return bread;
    }

    public void setBread(Bread bread) {
        this.bread = bread;
    }

    public Meat getMeat() {
        return meat;
    }

    public void setMeat(Meat meat) {
        this.meat = meat;
    }

    public Cheese getCheese() {
        return cheese;
    }

    public void setCheese(Cheese cheese) {
        this.cheese = cheese;
    }

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public ArrayList<Sauce> getSauces() {
        return sauces;
    }

    public void setSauces(ArrayList<Sauce> sauces) {
        this.sauces = sauces;
    }

    public ArrayList<RegularTopping> getRegularToppings() {
        return regularToppings;
    }

    public void setRegularToppings(ArrayList<RegularTopping> regularToppings) {
        this.regularToppings = regularToppings;
    }

    @Override
    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
