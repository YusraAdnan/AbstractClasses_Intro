package com.mycompany.abstractclasses;

class Rectangle extends Shape 
{
    private double length, width;

    public Rectangle(double length, double width, String color)
    {
        super(color);
        this.length = length;
        this.width = width;
    }
    
   /* The area() method is given another body specifc to this class but HAS to be used
    because the method is labeled as 'abstract' in the parent class */
    @Override
    public double area()
    {
        double areaRectangle = length * width;
        return areaRectangle;
    }
    
    @Override
    public void displayShapeDetails()
    {
        System.out.println("This is a rectangular shape"
                + "/n The color of the rectangle is: " + color);
    }
}
