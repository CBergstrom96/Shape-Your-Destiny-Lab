package org.example;

public class Circle extends Shape{
    private double pi = Math.PI;
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return pi * Math.pow(radius,2);
    }

    public double getPerimeter() {
        return 2.0 * pi * radius;
    }
}
