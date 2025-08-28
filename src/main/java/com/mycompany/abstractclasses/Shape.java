package com.mycompany.abstractclasses;

// Abstract class
public abstract class Shape
{
    protected String color;
    
    //Constructor
    public Shape(String color) 
    {
        this.color = color;
    }
    
    /* The key word 'abstract' means that this method needs to exist but with its own body
       In the declaration of this method there cannot be a body given to this method 
       Body only given to this method in child classes
    */
    public abstract double area();

    /* This is a normal method that can be inherited with its already existing body 
       This method can be overriden or can be left as is */
    
    public void displayShapeDetails()
    {
        System.out.println("This is a shape"
                + "\n The color of the shape is: " + color);
    }
    
}

    