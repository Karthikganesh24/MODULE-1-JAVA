# Ex.No: 1(E) – STRINGS AND MATH FUNCTION

## AIM:
To write and execute a Java program to demonstrate String operations and Math functions.

## ALGORITHM:
1. Start the program.
2. Import the necessary package java.util.
3. Declare and initialize a String variable.
4. Perform String operations such as finding the length and converting the string to uppercase.
5. Use Math functions such as sqrt(), pow() and max().
6. Display the results.
7. Stop the program.

## PROGRAM:
```
class Test
{
    public static void main(String args[])
    {
        String str = "Java Programming";

        System.out.println("String: " + str);
        System.out.println("String Length: " + str.length());
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());

        System.out.println("Square Root of 25: " + Math.sqrt(25));
        System.out.println("2 Power 3: " + Math.pow(2, 3));
        System.out.println("Maximum of 10 and 20: " + Math.max(10, 20));
    }
}
```

## output:

![alt text](output/image.png)

## RESULT:
Thus, the Java program to implement Strings and Math functions was successfully executed and the results were displayed.