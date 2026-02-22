package org.example;

public class IsocelesRightTriangle extends RightTriangle implements Polygon{

    public IsocelesRightTriangle(double length) {
        super(length, length);
    }

    public int numberOfSides() {
        return 3;
    }
}
