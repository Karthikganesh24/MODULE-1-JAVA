# Ex.No:2(C) ACCESS SPECIFIERS

## QUESTION:
Write a Java program to create a class called Smartphone with private instance variables brand, model, and storageCapacity. Provide public getter and setter methods to access and modify these variables. Add a method called increaseStorage() that takes an integer value and increases the storageCapacity by that value.

import java.util.Scanner;

class Smartphone {
    private String brand;
    private String model;
    private int storageCapacity;

    
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getStorageCapacity() {
        return storageCapacity;
    }

    
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setStorageCapacity(int storageCapacity) {
        this.storageCapacity = storageCapacity;
    }

   
    public void increaseStorage(int value) {
        if (value > 0) {
            this.storageCapacity += value;
        }
    }

    
    public void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Updated Storage Capacity: " + storageCapacity + " GB");
        System.out.println("------------------------------");
    }
}

//continue your code here


## AIM:
To write and execute a Java program to demonstrate encapsulation using private instance variables, getter and setter methods, and a method to increase smartphone storage capacity.

## ALGORITHM :

1. Start the program.
2. Create a class named Smartphone.
3. Declare private instance variables brand, model, and storageCapacity.
4. Define public getter and setter methods to access and modify the variables.
5. Define the increaseStorage() method to increase storage capacity by the given value.
6. Display the updated smartphone details.
7. Stop the program.


## PROGRAM:
 ```
import java.util.Scanner;

class Smartphone {
    private String brand;
    private String model;
    private int storageCapacity;

    
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getStorageCapacity() {
        return storageCapacity;
    }

    
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setStorageCapacity(int storageCapacity) {
        this.storageCapacity = storageCapacity;
    }

   
    public void increaseStorage(int value) {
        if (value > 0) {
            this.storageCapacity += value;
        }
    }

    
    public void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Updated Storage Capacity: " + storageCapacity + " GB");
        System.out.println("------------------------------");
    }
}
class prog{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String brand=sc.nextLine();
        String model=sc.nextLine();
        int storageCapacity=sc.nextInt();
        int value=sc.nextInt();
        
        Smartphone ob1=new Smartphone();
        
        ob1.setBrand(brand);
        ob1.setModel(model);
        ob1.setStorageCapacity(storageCapacity);
        ob1.increaseStorage(value);
        
        ob1.display();
        
        
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:
Thus, the Java program to demonstrate encapsulation using the Smartphone class, getter and setter methods, and the increaseStorage() method was successfully executed.