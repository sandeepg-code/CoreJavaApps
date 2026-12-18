package book.modernjava8.ch5;

import book.modernjava8.ch4.Dish;

import java.util.Arrays;
import java.util.List;

public class SpecialDishData {

    public List<Dish> getSpecialMenuList() {
        List<Dish> menu = Arrays.asList(
                new Dish("season fruit", true, 120, Dish.Type.OTHER),
                new Dish("prawns", false, 300, Dish.Type.FISH),
                new Dish("rice", true, 350, Dish.Type.OTHER),
                new Dish("chicken", false, 400, Dish.Type.MEAT),
                new Dish("french fries", true, 530, Dish.Type.MEAT)
        );
        return menu;
    }
}
