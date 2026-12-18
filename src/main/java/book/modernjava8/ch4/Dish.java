package book.modernjava8.ch4;

import lombok.Getter;

@Getter
public class Dish {

    private final String name;
    private final boolean vegetarian;
    private final int calories;
    private final Type type;

    public Dish(String name, boolean vegetarian, int calories, Type type) {
        this.name = name;
        this.vegetarian = vegetarian;
        this.calories = calories;
        this.type = type;
    }

    @Override
    public String toString() {
        return "'" + name + "\'";
        //return "{'" + name + "\'," + calories + "}";
        //return "'" + name + "\'," + vegetarian + "," + calories + "," + type + " | ";

        /*return "Dish{" +
                "name='" + name + '\'' +
                ", vegetarian=" + vegetarian +
                ", calories=" + calories +
                ", type=" + type +
                "}";*/
    }

    public enum Type { MEAT, FISH, OTHER }
}
