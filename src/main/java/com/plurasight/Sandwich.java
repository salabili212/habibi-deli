package com.plurasight;

import java.math.BigDecimal;

public class Sandwich {
    String typeOfBread;
    String typeOfMeats;
    String TypeOfCheese;
    String getTypeOfSauces;
    String[] regularTopping;//Todo:should change the name of this to a better variable name;
    BigDecimal price;




    public String getTypeOfBread() {
        return typeOfBread;
    }

    public void setTypeOfBread(String typeOfBread) {
        this.typeOfBread = typeOfBread;
    }

    public String getTypeOfMeats() {
        return typeOfMeats;
    }

    public void setTypeOfMeats(String typeOfMeats) {
        this.typeOfMeats = typeOfMeats;
    }

    public String getTypeOfCheese() {
        return TypeOfCheese;
    }

    public void setTypeOfCheese(String typeOfCheese) {
        TypeOfCheese = typeOfCheese;
    }

    public String getGetTypeOfSauces() {
        return getTypeOfSauces;
    }

    public void setGetTypeOfSauces(String getTypeOfSauces) {
        this.getTypeOfSauces = getTypeOfSauces;
    }

    public String[] getRegularTopping() {
        return regularTopping;
    }

    public void setRegularTopping(String[] regularTopping) {
        this.regularTopping = regularTopping;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
