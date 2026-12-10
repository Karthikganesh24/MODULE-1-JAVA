# Ex.No:4(C)  COMPOSITION IN JAVA

## QUESTION:
You are asked to simulate a simple Shape Drawing Tool using the Factory Design Pattern in Java.

You will implement a Shape interface with concrete classes for different shapes (Circle, Square, Rectangle). Using a ShapeFactory, your program will take shape names from user input and draw them accordingly. If the shape is unknown, print an error message.

Requirements:
Create a Shape interface with a draw() method.

Implement Circle, Square, and Rectangle classes that implement Shape and override the draw() method to print a specific message.

Implement a ShapeFactory class that returns the correct shape instance based on input.

In your main method, continuously read shape names from the user (using Scanner) until they type "exit" (case-insensitive).

For each valid shape name, create the shape and call draw().

For invalid shapes, print: Invalid shape: <name>

For example:

Input	Result
circle
square
rectangle
exit
Drawing Circle
Drawing Square
Drawing Rectangle


## AIM:
To write and execute a Java program to demonstrate the Factory Design Pattern by creating different shape objects dynamically using a factory class.

## ALGORITHM :
1. Start the program.
2. Import the necessary package java.util.
3. Create an interface named Shape with an abstract method draw().
4. Create a class named Circle that implements the Shape interface and override the draw() method to display "Drawing Circle".
5. Create a class named Square that implements the Shape interface and override the draw() method to display "Drawing Square".
6. Create a class named Rectangle that implements the Shape interface and override the draw() method to display "Drawing Rectangle".
7. Create a class named ShapeFactory with a method to create shape objects based on the given shape name.
8. Use conditional statements to return the appropriate shape object.
9. If the shape name is invalid, return null.
10. In the main method, create a Scanner object to read shape names continuously.
11. If the user enters "exit", terminate the program.
12. Otherwise, call the factory method to create the required shape object.
13. If the object is valid, call the draw() method; otherwise, display "Invalid shape: " followed by the entered name.
14. Stop the program.	





## PROGRAM:
 ```
import java.util.*;

interface shape{
    void draw();
}

class Circle implements shape{
    public void draw(){
        System.out.println("Drawing Circle");
    }
}
class Square implements shape{
    public void draw(){
        System.out.println("Drawing Square");
    }
}
class Rectangle implements shape{
    public void draw(){
        System.out.println("Drawing Rectangle");
    }
}

class ShapeFactory{
    public void callParticularMethod(String name){
        shape shape;
        if(name.equalsIgnoreCase("Circle")){
            shape=new Circle();
            shape.draw();
        }else if(name.equalsIgnoreCase("Square")){
            shape=new Square();
            shape.draw();
        }else if(name.equalsIgnoreCase("Rectangle")){
            shape=new Rectangle();
            shape.draw();
        }else{
            System.out.println("Invalid shape: "+name);
        }
    }
}

class prog{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String name=null;
        ShapeFactory obj=new ShapeFactory();
        
        while(true){
            name=sc.next();
            if(name.equalsIgnoreCase("exit")== false){
                obj.callParticularMethod(name);
            }
            else{
                break;
            }
        }
    }
}
```


## OUTPUT:

![alt text](image.png)

## RESULT:
Thus, the Java program to implement the Factory Design Pattern using a Shape interface and ShapeFactory class was successfully executed and the expected output was obtained.