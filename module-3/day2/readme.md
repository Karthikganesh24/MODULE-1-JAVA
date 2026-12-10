# Ex.No:3(b) POLYMORPHISM

## QUESTION:
Write a Java program that calculates the area of different shapes using method overloading. Create a class AreaCalculator with:

area(int side) for square

area(int length, int breadth) for rectangle

area(double radius) for circle

For example:

Input	Result
4 
5 6 
3.0
Area of square: 16
Area of rectangle: 30
Area of circle: 28.274333882308138


## AIM:
To write and execute a Java program to calculate the area of different shapes using the concept of method overloading.

## ALGORITHM :
1. Start the program.
2. Import the necessary package java.util.
3. Create a class named AreaCalculator.
4. Define an overloaded method area(int side) to calculate the area of a square.
5. Define another overloaded method area(int length, int breadth) to calculate the area of a rectangle.
6. Define an overloaded method area(double radius) to calculate the area of a circle.
7. Use the formula to calculate the area of each shape.
8. Create the main class and instantiate the AreaCalculator object.
9. Get the required inputs from the user using the Scanner class.
10. Call the overloaded methods and display the calculated areas.
11. Stop the program.




## PROGRAM:
 ```
import java.util.*;

class AreaCalculator {

    int area(int side) {
        return side * side;
    }

    int area(int length, int breadth) {
        return length * breadth;
    }

    double area(double radius) {
        return Math.PI * radius * radius;
    }
}

class prog {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        AreaCalculator obj = new AreaCalculator();

        int side = sc.nextInt();
        int length = sc.nextInt();
        int breadth = sc.nextInt();
        double radius = sc.nextDouble();

        System.out.println("Area of square: " + obj.area(side));
        System.out.println("Area of rectangle: " + obj.area(length, breadth));
        System.out.println("Area of circle: " + obj.area(radius));

        sc.close();
    }
}

```

## OUTPUT:

![alt text](image.png)

## RESULT:
Thus, the Java program to calculate the area of square, rectangle, and circle using method overloading was successfully executed and the expected output was obtained.