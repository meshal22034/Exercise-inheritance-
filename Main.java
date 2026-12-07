package org.example;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Circle c1 = new Circle(5, "Red", true);
        System.out.println("CIRCLE");
        System.out.println(c1);
        System.out.println("Area " + c1.getArea());
        System.out.println("Perimeter " + c1.getPerimeter());

        System.out.println("----------------");
        Rectangle r1 = new Rectangle(4, 6, "Blue", false);
        System.out.println("RECTANGLE");
        System.out.println(r1);
        System.out.println("Area " + r1.getArea());
        System.out.println("Perimeter " + r1.getPerimeter());
        System.out.println("----------------");

        Square s1 = new Square(5, "Green", true);
        System.out.println("SQUARE");
        System.out.println(s1);
        System.out.println("Area: " + s1.getArea());
        System.out.println("Perimeter " + s1.getPerimeter());
    }
}



