package model;

import model.constants.Colour;
import model.constants.Discount;

import java.util.Objects;

public class Apple extends Food{

    private String colour;

    public Apple(int amount, double price, String colour){
        super.amount = amount;
        super.price = price;
        super.isVegetarian = true;
        this.colour = colour;
    }

    @Override
    public double getDiscount(){
        if (Objects.equals(this.colour, Colour.RED)){
            return Discount.DISCOUNT_AMOUNT;
        } else {
            return 0;
        }
    }
}
