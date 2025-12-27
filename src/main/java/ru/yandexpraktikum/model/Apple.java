package ru.yandexpraktikum.model;

import ru.yandexpraktikum.model.constants.Colour;
import ru.yandexpraktikum.model.constants.Discount;

public class Apple extends Food {
    private String colour;

    public Apple(int amount, double price, String colour) {
        this.amount = amount;
        this.price = price;
        isVegetarian = true;
        this.colour = colour;
    }

    @Override
    public double getDiscount() {
        if (Colour.RED.equals(colour)) {
            return Discount.DISCOUNT_SIXTY_PERCENT;
        }
        return Discount.DISCOUNT_ZERO_PERCENT;
    }
}
