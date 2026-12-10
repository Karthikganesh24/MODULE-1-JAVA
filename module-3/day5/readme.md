# Ex.No:3(E) INNER CLASS

## QUESTION:
Write a Java program to check if a number is an Armstrong number using Math.pow() and the Integer wrapper class. Take input from the user.

Input	Result
153
153 is an Armstrong number.


## AIM:
To write and execute a Java program to check whether a given number is an Armstrong number using the Math.pow() method and the Integer wrapper class.

## ALGORITHM :
1. Start the program.
2. Import the necessary package java.util.
3. Create a Scanner object to get input from the user.
4. Read the number and store it using the Integer wrapper class.
5. Convert the integer into a string to find the number of digits.
6. Initialize a variable sum to 0.
7. Extract each digit using the modulus (%) operator.
8. Calculate the power of each digit using Math.pow() with the number of digits.
9. Add the calculated values to the sum.
10. Remove the last digit using the division (/) operator.
11. Compare the sum with the original number.
12. If both are equal, display that the number is an Armstrong number; otherwise, display that it is not an Armstrong number.
13. Stop the program.


## PROGRAM:
 ```
import java.util.*;

class Armstrong {
    public int checkArmstrong(Integer num){
        int length=Integer.toString(num).length();
        int res=0;
        int rem;
        
        while(num>0){
            rem=num%10;
            res=res+(int)Math.pow(rem,length);
            num=num/10;
        }
        return res;
        
    }
}

class prog{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Integer num=sc.nextInt();
        
        Armstrong  obj=new Armstrong ();
        
        if(obj.checkArmstrong(num)==num){
            System.out.println(num+" is an Armstrong number.");
        }else{
            System.out.println(num+" is not an Armstrong number.");
        }
        
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:
Thus, the Java program to check whether a given number is an Armstrong number using Math.pow() and the Integer wrapper class was successfully executed and the expected output was obtained.