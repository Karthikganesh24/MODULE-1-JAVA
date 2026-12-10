# Ex.No:2(D) VARIABLE SCOPE AND CONSTRUCTOR

## QUESTION:
Write a program to access a static variable using both class name and object.

Input	Result
48
        Accessing using class name: 48
        Accessing using object: 48

## AIM:
To write and execute a Java program to demonstrate accessing a static variable using both the class name and an object.

## ALGORITHM :
1. Start the program.
2. Create a class named StaticDemo.
3. Declare a static integer variable and initialize it with the value 48.
4. Access the static variable using the class name.
5. Create an object of the StaticDemo class.
6. Access the static variable using the object.
7. Display both results.
8. Stop the program.


## PROGRAM:
 ```
import java.util.*;

class Main{
    public static int num;
}

class prog{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        
        Main obj=new Main();
        Main.num=a;
        System.out.println("Accessing using class name: "+Main.num);
        System.out.println("Accessing using object: "+obj.num);
        
    }
} 
```

## OUTPUT:

![alt text](image.png)

## RESULT:
Thus, the Java program to access a static variable using both the class name and object was successfully executed.