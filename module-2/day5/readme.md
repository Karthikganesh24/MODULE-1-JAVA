# Ex.No:2(E) ACCESS MODIFIERS

## QUESTION:
Create a class Calculator with: One non-static method add(int a, int b) that returns the sum, One static method info() that says "Calculator is ready".


import java.util.Scanner;

class Calculator {
   // Your Methods here
}

class prog {
    public static void main(String[] args) {
         // Your Function Initiation here
    }
}

 

For example:

Input	Result
10
20      Calculator is ready
        Sum: 30


## AIM:
To write and execute a Java program to demonstrate static and non-static methods using a Calculator class.

## ALGORITHM :
1. Start the program.
2. Import the necessary package java.util.
3. Create a class named Calculator.
4. Define a non-static method add() to return the sum of two integers.
5. Define a static method info() to display "Calculator is ready".
6. Create a Scanner object to get two integer inputs from the user.
7. Call the static method using the class name.
8. Create an object of the Calculator class.
9. Call the non-static add() method using the object.
10. Display the sum.
11. Stop the program.





## PROGRAM:
 ```
import java.util.*;

class Calculator{
    public int add(int a, int b){
        return a+b;
    }
    public static void info(){
        System.out.println("Calculator is ready");
    }
    
}

class prog{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        
        Calculator obj=new Calculator();
        int sum=obj.add(a,b);
        obj.info();
        System.out.println("Sum: "+sum);
    }
}
```

## OUTPUT:
![alt text](image.png)


## RESULT:
Thus, the Java program to demonstrate static and non-static methods using the Calculator class was successfully executed.