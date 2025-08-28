package com.mycompany.abstractclasses;

import java.util.Scanner;

/**
 *
 * @author yusra
 */
public class Main {

    public static void main(String[] args) 
    {
        Scanner scan = new Scanner(System.in);
        // Shape s = new Shape(); // Error → cannot instantiate abstract class

//        Shape c = new Circle(5, "Red");   // allowed via subclass
//        Shape r = new Rectangle(4, 6, "Pink");
//
//        c.displayShapeDetails();// inherited non abstract method
//        
//        //Printing out the area of circle calculated by the abstract method 
//        System.out.println("Circle area: " + c.area());

//        r.displayShapeDetails(); //inherited non abstract method
//        System.out.println("Rectangle area: " + r.area());
        
        System.out.print("Enter the Circle's radius: ");
        double radius = scan.nextDouble();
        scan.nextLine();
        
        System.out.print("Enter the Circle's color: ");
        String color = scan.nextLine();
        
        Circle circle = new Circle(radius, color);
        System.out.println("Circle Area: " + circle.area());
        circle.displayShapeDetails();
        
        System.out.print("Enter the Rectangle's Width: ");
        double width = scan.nextDouble();
        scan.nextLine();
        
        System.out.print("Enter the Rectangle's Length: ");
        double length = scan.nextDouble();
        scan.nextLine();
        
        System.out.print("Enter the Rectangle's color: ");
        String RectangleColor = scan.nextLine();
        
        Rectangle rectangle = new Rectangle(width, length, RectangleColor);
        System.out.println("Rectangle Area: " + rectangle.area());
        rectangle.displayShapeDetails();
        
    }
}
