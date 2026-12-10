## Ex.No: 2(B) – METHODS

## AIM:
To write and execute a Java program to demonstrate the declaration, definition and calling of methods.

## ALGORITHM:
1. Start the program.
2. Import the necessary package java.util.
3. Create a class named Calculator.
4. Define a method named add() to add two numbers.
5. Create an object for the Calculator class.
6. Call the add() method using the object.
7. Display the result.
8. Stop the program.

## PROGRAM:
```
import java.util.*;

class Calculator
{
    int add(int a, int b)
    {
        return a + b;
    }
}

class Test
{
    public static void main(String args[])
    {
        Calculator obj = new Calculator();

        int result = obj.add(10, 20);

        System.out.println("Addition: " + result);
    }
}
```

## Output:

![alt text](output/image.png)

## RESULT:
Thus, the Java program to demonstrate the concept of Methods was successfully executed.