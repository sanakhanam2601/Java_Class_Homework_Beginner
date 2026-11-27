class Shape { String color; void displayColor() { System.out.println("Color: " + color); } }
class Circle extends Shape { double radius; double calculateArea() { return 3.14 * radius * radius; } }
class Rectangle extends Shape { double length, width; double calculateArea() { return length * width; } }
public class ShapeDemo { public static void main(String[] args) { Circle c=new Circle(); c.color="Red"; c.radius=5; c.displayColor(); System.out.println("Circle Area: " + c.calculateArea()); Rectangle r=new Rectangle(); r.color="Blue"; r.length=4; r.width=6; r.displayColor(); System.out.println("Rectangle Area: " + r.calculateArea()); } }
