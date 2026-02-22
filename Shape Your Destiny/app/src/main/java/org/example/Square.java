package org.example;

public class Square extends Rectangle implements Polygon{

    public Square(double length) {
        super(length, length);
    }

    public int numberOfSides() {
        return 4;
    }
    
}