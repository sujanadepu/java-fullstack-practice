/*
4. Write a program to create a class Rectangle with data members length and breadth.
Create a method area() which finds the area of the rectangle.
Use constructors to assign values to data members.
*/
package JavaPrograms;

// Assignment 4: Initialize rectangle dimensions using a constructor.
class Rectangle {
    int length, breadth ;

    Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

     int area() {
        return length * breadth;
    }
}

public class Q037_RectangleConstructor {
    public static void main(String[] args) {
        Rectangle rectangle1 = new Rectangle(12, 5);
        System.out.println("Area = " + rectangle1.area());
    }
}

