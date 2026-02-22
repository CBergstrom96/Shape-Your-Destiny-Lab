package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {
  @Test
  void circleAreaWorks() {
    Circle myCircle = new Circle(10.0);
    assertEquals(314.15, myCircle.getArea(), 0.01);
  }
  
  @Test
  void circlePerimeterWorks() {
    Circle myCircle = new Circle(10.0);
    assertEquals(62.83, myCircle.getPerimeter(), 0.01);
  }

  @Test
  void rectangleAreaWorks() {
    Rectangle myRectangle = new Rectangle(7.0, 14.0);
    assertEquals(98.0, myRectangle.getArea(),0.01);
  }

  @Test
  void rectanglePerimeterWorks() {
    Rectangle myRectangle = new Rectangle(7.0, 14.0);
    assertEquals(42.0, myRectangle.getPerimeter(),0.01);
  }

  @Test
  void rectangleSidesCorrect() {
    Rectangle myRectangle = new Rectangle(7.0, 14.0);
    assertEquals(4, myRectangle.numberOfSides());
  }

  @Test
  void rightTriangleleAreaWorks() {
    RightTriangle myRightTriangle = new RightTriangle(8.0, 16.0);
    assertEquals(64.0, myRightTriangle.getArea(),0.01);
  }

  @Test
  void rightTrianglePerimeterWorks() {
    RightTriangle myRightTriangle = new RightTriangle(8.0, 16.0);
    assertEquals(41.88, myRightTriangle.getPerimeter(),0.01);
  }

  @Test
  void rightTriangleSidesCorrect() {
    RightTriangle myRightTriangle = new RightTriangle(8.0, 16.0);
    assertEquals(3, myRightTriangle.numberOfSides());
  }

  @Test
  void squareAreaWorks() {
    Square mySquare = new Square(5.0);
    assertEquals(25.0, mySquare.getArea(),0.01);
  }

  @Test
  void squarePerimeterWorks() {
    Square mySquare = new Square(5.0);
    assertEquals(20.0, mySquare.getPerimeter(),0.01);
  }

  @Test
  void squareSidesCorrect() {
    Square mySquare = new Square(3.0); {
      assertEquals(4, mySquare.numberOfSides());
    }
  }

  @Test
  void isocelesAreaWorks() {
    IsocelesRightTriangle myIsoceles = new IsocelesRightTriangle(5.0);
    assertEquals(12.5, myIsoceles.getArea(),0.01);
  }

  @Test
  void isocelesPerimeterWorks() {
    IsocelesRightTriangle myIsoceles = new IsocelesRightTriangle(5.0);
    assertEquals(17.07, myIsoceles.getPerimeter(),0.01);
  }

  @Test
  void isocelesSidesWorks() {
    IsocelesRightTriangle myIsoceles = new IsocelesRightTriangle(5.0);
    assertEquals(3, myIsoceles.numberOfSides());
  }

}
