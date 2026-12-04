package com.plurasight;

import java.math.BigDecimal;

public class Chips extends Item {
    private ChipFlavor flavor;
    private BigDecimal price;

    // All chip flavors cost the same per bag.
    public void addChips(ChipFlavor flavor){
        this.flavor = flavor;
        addPrice(2.75);

    }


    @Override
    void addPrice(double price){
        this.price = BigDecimal.valueOf(price);

    }

    @Override
    BigDecimal getPrice(){
        return this.price;
    }

    public String chipDetails(){
        return this.flavor + " Chips  .......  $" + this.price;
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
