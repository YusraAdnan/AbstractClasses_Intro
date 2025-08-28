/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.abstractclasses;

//Subclass: Circle
class Circle extends Shape
{
    private double radius;

    public Circle(double radius, String color) 
    {
        super(color);
        this.radius = radius;
    }

    /* This method is the abstract method declared in the parent class that HAS to be used but needs
    to be given a body of its own specific to this class*/
    
    @Override
    public double area() 
    {
        /* π × r × r */
        double circleArea = Math.PI * radius * radius;
        return circleArea;
    }
    
    
}

