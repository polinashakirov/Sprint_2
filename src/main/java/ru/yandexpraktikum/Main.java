package ru.yandexpraktikum;

import ru.yandexpraktikum.model.Apple;
import ru.yandexpraktikum.model.Food;
import ru.yandexpraktikum.model.Meat;
import ru.yandexpraktikum.model.constants.Colour;
import ru.yandexpraktikum.service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(5, 100.0);
        Apple redApples = new Apple(10, 50, Colour.RED);
        Apple greenApples = new Apple(8, 60, Colour.GREEN);

        Food[] foods = new Food[]{meat, redApples, greenApples};
        ShoppingCart shoppingCart = new ShoppingCart(foods);

        System.out.println(shoppingCart.getTotalPriceWithoutDiscount());
        System.out.println(shoppingCart.getTotalPriceWithDiscount());
        System.out.println(shoppingCart.getTotalPriceIsVegetarianWithoutDiscount());
    }
}
