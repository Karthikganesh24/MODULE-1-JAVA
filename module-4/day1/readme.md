# Ex.No:4(A) EXCEPTION HANDLING

## QUESTION:
Write a program that reads two integers and divides the first by the second. Handle the case when division by zero occurs.


## AIM:
To write and execute a Java program to demonstrate exception handling using the try-catch block by handling the ArithmeticException caused by division by zero.

## ALGORITHM :
1. Start the program.
2. Import the necessary package java.util.
3. Create a Scanner object to get input from the user.
4. Read two integer values from the user.
5. Place the division operation inside the try block.
6. Divide the first number by the second number.
7. Display the result if the division is successful.
8. Use the catch block to handle the ArithmeticException.
9. If the second number is zero, display "Error: Division by zero".
10. Stop the program.


## PROGRAM:
 ```
import java.util.*;

class prog{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        
        int a=sc.nextInt();
        int b=sc.nextInt();
        
        try{
            int result=a/b;
            System.out.println("Result: "+result);
        }catch(ArithmeticException obj){
            System.out.println("Error: Division by zero");
        }
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:
Thus, the Java program to perform division and handle division-by-zero exceptions using the try-catch block was successfully executed and the expected output was obtained.