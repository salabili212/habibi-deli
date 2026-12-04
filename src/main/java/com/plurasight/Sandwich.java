package com.plurasight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;

public class Sandwich extends Item{
    private Bread bread;
    // Each selected meat or cheese stores whether the customer requested an extra portion.
    private HashMap<Meat,Boolean> meat = new HashMap<>();
    private HashMap<Cheese,Boolean> cheese = new HashMap<>();
    private ArrayList<Sides> side = new ArrayList<>();
    private ArrayList<Sauce> sauces = new ArrayList<>();
    private ArrayList<RegularTopping>  regularToppings = new ArrayList<>();
    private Size size;
    private BigDecimal price = BigDecimal.ZERO;
    private boolean isToasted;

    // Saves the bread choice and adds the base price for the sandwich size.
    public void chooseBread(Bread bread){
        this.bread = bread;
        switch (size){
            case LARGE -> addPrice(8.50);
            case MEDIUM -> addPrice(7);
            case SMALL -> addPrice(5.50);
        }
    }

    // The regular portion was already charged, so add only the extra portion price.
    public void addMeat(Meat meat,Boolean extra){
        if(this.meat.containsKey(meat) && this.meat.get(meat) == false) {
            if(extra == true){
                this.meat.put(meat,extra);
                switch (size) {
                    case LARGE -> addPrice(1.5);
                    case MEDIUM -> addPrice(1);
                    case SMALL -> addPrice(.50);
                }
            }
            return;
        }else if(this.meat.containsKey(meat) && this.meat.get(meat) == true) {
            System.out.println("Your sandwich already has an extra portion of this meat. Please choose a different meat.");
            return;
        }else{
            this.meat.put(meat, extra);
            if(extra) {
                switch (this.size) {
                    case LARGE -> addPrice(4.5);
                    case MEDIUM -> addPrice(3);
                    case SMALL -> addPrice(1.5);
                }
            }else{
                this.meat.put(meat,extra);
                switch (this.size) {
                    case LARGE -> addPrice(3);
                    case MEDIUM -> addPrice(2);
                    case SMALL -> addPrice(1);
                }
            }
        }
    }



    // The regular portion was already charged, so add only the extra portion price.
    public void addCheese(Cheese cheese,boolean extra){
        if(this.cheese.containsKey(cheese) && this.cheese.get(cheese) == false) {
            if(extra == true){
                this.cheese.put(cheese,extra);
                switch (size) {
                    case LARGE -> addPrice(.90);
                    case MEDIUM -> addPrice(.60);
                    case SMALL -> addPrice(.30);
                }
            }
            return;
        }else if(this.cheese.containsKey(cheese) && this.cheese.get(cheese) == true) {
            System.out.println("Your sandwich already has an extra portion of this cheese. Please choose a different cheese.");
            return;
        }else{
            this.cheese.put(cheese, extra);
            if(extra) {
                switch (size) {
                    case LARGE -> addPrice(3.15);
                    case MEDIUM -> addPrice(2.10);
                    case SMALL -> addPrice(1.05);
                }
            }else{
                this.cheese.put(cheese,extra);
                switch (size) {
                    case LARGE -> addPrice(2.25);
                    case MEDIUM -> addPrice(1.50);
                    case SMALL -> addPrice(.75);
                }
            }
        }
    }


    // Adds each selected regular topping once. Regular toppings are included in the price.
    public void addRegularToppings(RegularTopping regularToppings){
        if(this.regularToppings.contains(regularToppings)){
            System.out.println("Already added if need pick another topping.");
        }else{
            this.regularToppings.add(regularToppings);
        }
    }

    // Adds each selected sauce once. Sauces are included in the price.
    public void addSauce(Sauce sauce){
        if (this.sauces.contains(sauce)){
            System.out.println("Already added if need pick another sauce.");
        }else{
            this.sauces.add(sauce);
        }
    }


    // Each side is included in the price and can be selected once.
    public void addSide(Sides side){
        if (this.side.contains(side)){
            System.out.println("Already added if need pick another side.");
        }else{
            this.side.add(side);
        }

    }


    @Override
    void addPrice(double price){
        BigDecimal p = BigDecimal.valueOf(price);
        this.price = this.price.add(p);
    }
    public void removeRegularTopping(RegularTopping topping){
        this.regularToppings.remove(topping);
    }


    public Bread getBread() {
        return bread;
    }

    public void setBread(Bread bread) {
        this.bread = bread;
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

    public String sandwichDetail(){
        if(meat == null){
            return this.size + " " +  "sandwich  ....  $"+ this.price;
        } else{
            return this.size + " " + this.meat + "sandwich  ....  $"+ this.price;
        }

    }

    @Override
    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public HashMap<Meat, Boolean> getMeat() {
        return meat;
    }

    public void setMeat(HashMap<Meat, Boolean> meat) {
        this.meat = meat;
    }

    public HashMap<Cheese, Boolean> getCheese() {
        return cheese;
    }

    public void setCheese(HashMap<Cheese, Boolean> cheese) {
        this.cheese = cheese;
    }

    public ArrayList<Sides> getSide() {
        return side;
    }

    public void setSide(ArrayList<Sides> side) {
        this.side = side;
    }

    public boolean isToasted() {
        return isToasted;
    }

    public void setToasted(boolean toasted) {
        isToasted = toasted;
    }
}
