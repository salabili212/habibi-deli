package com.plurasight;

import java.math.BigDecimal;

public class Chips extends Item {
    ChipFlavor flavor;
    BigDecimal price;

    public void addChips(ChipFlavor flavor){
        this.flavor = flavor;
        addPrice(2.75);

    }

    @Override
    void addPrice(double price){
        BigDecimal convertToBigDecimalPrice = BigDecimal.valueOf(price);
        this.price = convertToBigDecimalPrice;

    }

    @Override
    BigDecimal getPrice(){
        return this.price;
    }

    public String chipDetails(){
        return this.flavor + "  .......  $" + this.price;
    }



    public ChipFlavor getFlavor() {
        return flavor;
    }

    public void setFlavor(ChipFlavor flavor) {
        this.flavor = flavor;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
