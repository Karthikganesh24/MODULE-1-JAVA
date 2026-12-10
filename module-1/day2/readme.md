# Ex.No: 1(B) – CONDITIONAL STATEMENT

## AIM:
To write a Java program to check whether a given number is even or odd using the if-else statement.

## ALGORITHM:
1. Start the program.
2. Import the necessary package java.util.
3. Create a Scanner object to get input from the user.
4. Read an integer from the user.
5. Check whether the number is divisible by 2 using the if-else statement and display the result.
6. Stop the program.

## PROGRAM:
```
import java.util.Scanner;

class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 2 == 0)
        {
            System.out.println("The number is Even");
        }
        else
        {
            System.out.println("The number is Odd");
        }

        sc.close();
    }
}
```

## Output:

![alt text](output/image.png)

## RESULT:
Thus, the Java program to check whether a given number is even or odd using conditional statements was executed successfully.