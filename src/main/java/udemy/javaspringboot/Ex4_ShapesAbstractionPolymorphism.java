package udemy.javaspringboot;

import java.util.ArrayList;
import java.util.List;

/**
 * Shapes with Abstraction and Polymorphism
 * Build a small shape hierarchy:
 *
 * Shape is an abstract class with abstract methods double area() and String name().
 *
 * Circle(double radius) has area π × r² and name "Circle".
 *
 * Rectangle(double width, double height) has area width × height and name "Rectangle".
 *
 * Square(double side) extends Rectangle and overrides name() to return "Square".
 *
 * ShapeUtils.totalArea(List<Shape> shapes) returns the sum of all areas.
 *
 * totalArea should work with any shape without checking its type. That is polymorphism.
 *
 * Learning Objective: Model related classes with an abstract class, inheritance and method overriding, then use them polymorphically.
 */
abstract class Shape {
    abstract double area();
    abstract String name();
}

class Circle extends Shape {
    private double radius;
    Circle(double radius) {
        // TODO: store the radius
        this.radius = radius;
    }

    @Override
    double area() {
        double piValue = Math.PI; //3.142857142857143;
        System.out.println("Radius: " + this.radius + " and pi: " + piValue);

        double circleArea = piValue*this.radius*this.radius;
        System.out.println("Circle Area: " + circleArea);
        return circleArea;// TODO

    }

    @Override
    String name() {
        return "Circle"; // TODO
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    Rectangle(double width, double height) {
        // TODO: store width and height
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return this.height*this.width; // TODO
    }

    @Override
    String name() {
        return "Rectangle"; // TODO
    }
}

class Square extends Rectangle {

    Square(double side) {
        super(side, side); // TODO
    }
}

class ShapeUtils {
    static double totalArea(List<Shape> shapes) {
        double totalArea = 0;
        for (Shape shape : shapes)
            totalArea += shape.area();
        return totalArea; // TODO
    }
}

public class Ex4_ShapesAbstractionPolymorphism {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();
        Circle circle = new Circle(2);
        Rectangle rectangle = new Rectangle(2,2);
        Square square = new Square(2);
        shapes.add(circle);
        shapes.add(rectangle);
        shapes.add(square);
        ShapeUtils.totalArea(shapes);
    }
}
