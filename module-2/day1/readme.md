# Ex.No: 2(A) – CLASS AND OBJECT

## AIM:
To write and execute a Java program to create a class, define its data members and access them using an object.

## ALGORITHM:
1. Start the program.
2. Import the necessary package java.util.
3. Create a class named Student.
4. Declare variables such as name and age.
5. Create an object for the Student class.
6. Access the variables using the object.
7. Display the details.
8. Stop the program.

## PROGRAM:
```
import java.util.*;

class Student
{
    String name = "John";
    int age = 20;
}

class Test
{
    public static void main(String args[])
    {
        Student obj = new Student();

        System.out.println("Student Details");
        System.out.println("Name: " + obj.name);
        System.out.println("Age: " + obj.age);
    }
}
```

## Output:

![alt text](output/image.png)

## RESULT:
Thus, the Java program to demonstrate the concept of Class and Objects was successfully executed.