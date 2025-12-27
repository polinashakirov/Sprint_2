package ru.yandexpraktikum.service;

import ru.yandexpraktikum.model.Food;

public class ShoppingCart {
    Food[] foods;

    public ShoppingCart(Food[] foods) {
        this.foods = foods;
    }

    public double getTotalPriceWithoutDiscount() {
        double sum = 0;
        for (int i = 0; i < foods.length; i++) {
            sum = sum + foods[i].getPrice() * foods[i].getAmount();
        }
        return sum;
    }

    public double getTotalPriceWithDiscount() {
        double sum = 0;
        for (int i = 0; i < foods.length; i++) {
            sum = sum + foods[i].getPrice() * foods[i].getAmount() * (1 - foods[i].getDiscount() / 100.0);
        }
        return sum;
    }

    public double getTotalPriceIsVegetarianWithoutDiscount() {
        double sum = 0;
        for (int i = 0; i < foods.length; i++) {
            if (foods[i].isVegetarian()) {
                sum = sum + foods[i].getPrice() * foods[i].getAmount();
            }
        }
        return sum;
    }
}
