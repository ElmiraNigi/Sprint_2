package model;

import static model.constans.Color.*;
import static model.constans.Discount.*;

public class Apple extends Food {
    private String color;

    public Apple(int amount, double price, String color) {
        this.amount = amount;
        this.price = price;
        this.color = color;
        this.isVegetarian = true;
    }

    @Override
    public double getDiscount() {
        if (color.equals(RED)) {
            return DISCOUNT60;
        }
        else
            return DISCOUNT0;
    }
}