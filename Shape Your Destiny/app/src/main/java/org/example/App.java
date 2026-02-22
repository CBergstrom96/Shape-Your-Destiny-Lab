package org.example;

public class App {
  public static void main(String[] args) {
    Circle myCircle = new Circle(10);
    IsocelesRightTriangle myIsocelesRightTriangle = new IsocelesRightTriangle(10);
    Rectangle myRectangle = new Rectangle(10, 20);
    RightTriangle myRightTriangle = new RightTriangle(10, 20);
    Square mySquare = new Square(10);


    System.out.println("myCircle area/perimeter: " + myCircle.getArea() + " || " + myCircle.getPerimeter());
    System.out.println("myIsocelesRightTriangle area/perimeter/sides: " + myIsocelesRightTriangle.getArea() + " || " + myIsocelesRightTriangle.getPerimeter() + " || " + myIsocelesRightTriangle.numberOfSides());
    System.out.println("myRectangle area/perimeter/sides: " + myRectangle.getArea() + " || " + myRectangle.getPerimeter() + " || " + myRectangle.numberOfSides());
    System.out.println("myRightTriangle area/perimeter/sides: " + myRightTriangle.getArea() + " || " + myRightTriangle.getPerimeter() + " || " + myRightTriangle.numberOfSides());
    System.out.println("mySquare area/perimeter/sides: " + mySquare.getArea() + " || " + mySquare.getPerimeter() + " || " + mySquare.numberOfSides());
  }
}
