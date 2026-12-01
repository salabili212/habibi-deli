package com.plurasight;

import java.math.BigDecimal;

public abstract class Item {
    abstract void addPrice(double price);
    abstract BigDecimal getPrice();
}
