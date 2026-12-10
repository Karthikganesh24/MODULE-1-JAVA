# Ex.No:3(C) ABSTRACTION

## QUESTION:
Create an abstract class Employee with method calculatePay(). Extend it to HourlyEmployee and SalariedEmployee.

Input Format:

- The first line contains an integer:
    1 → for HourlyEmployee  
    2 → for SalariedEmployee

- If input is 1 (HourlyEmployee):
    The second line contains two values:
    - hours worked (integer)
    - rate per hour (double)

- If input is 2 (SalariedEmployee):
    The second line contains one value:
    - monthly salary (double)

Output Format:

- A single line containing the calculated pay formatted to two decimal places.

 

For example:

Input	Result
1
40 
15.5
620.00
2 
75000
75000.00


## AIM:
To write and execute a Java program to demonstrate the concept of abstraction using an abstract class and method overriding.

## ALGORITHM :
1. Start the program.
2. Import the necessary package java.util.
3. Create an abstract class named Employee.
4. Declare an abstract method calculatePay() inside the Employee class.
5. Create a subclass named HourlyEmployee that extends the Employee class.
6. Define the calculatePay() method to calculate pay using hours worked multiplied by rate per hour.
7. Create another subclass named SalariedEmployee that extends the Employee class.
8. Define the calculatePay() method to return the monthly salary.
9. Create the main class and instantiate the Scanner class to get user input.
10. Read the employee type and the corresponding salary details.
11. Call the calculatePay() method and display the result formatted to two decimal places.
12. Stop the program.




## PROGRAM:
 ```

import java.util.*;

abstract class Employee {
    abstract double calculatePay();
}

class HourlyEmployee extends Employee {
    int hours;
    double rate;

    HourlyEmployee(int hours, double rate) {
        this.hours = hours;
        this.rate = rate;
    }

    @Override
    double calculatePay() {
        return hours * rate;
    }
}

class SalariedEmployee extends Employee {
    double salary;

    SalariedEmployee(double salary) {
        this.salary = salary;
    }

    @Override
    double calculatePay() {
        return salary;
    }
}

class prog {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice = sc.nextInt();
        Employee emp;

        if (choice == 1) {
            int hours = sc.nextInt();
            double rate = sc.nextDouble();

            emp = new HourlyEmployee(hours, rate);
        } 
        else {
            double salary = sc.nextDouble();

            emp = new SalariedEmployee(salary);
        }

        System.out.printf("%.2f%n", emp.calculatePay());

        sc.close();
    }
}

```


## OUTPUT:

![alt text](image.png)

## RESULT:
Thus, the Java program to demonstrate abstraction using an abstract class and method overriding was successfully executed and the expected output was obtained.