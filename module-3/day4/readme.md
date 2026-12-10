# Ex.No:3(D)    INTERFACE 

## QUESTION:
You are programming bots that analyze weather data. Each bot must implement a common interface and give a prediction.


 Bot Types:

SunBot: Predicts "HOT" if temperature > 30, else "MODERATE".

RainBot: Predicts "COLD" if temperature < 20, else "WARM".

Input:

temperature
botType (1 for SunBot, 2 for RainBot)Output:
Prediction as a string.

For example:

Input	Result
35 1
HOT


## AIM:
To write and execute a Java program to demonstrate the concept of interfaces by implementing different weather prediction bots.

## ALGORITHM :
1. Start the program.
2. Import the necessary package java.util.
3. Create an interface named WeatherBot.
4. Declare an abstract method predict(int temperature) inside the interface.
5. Create a class named SunBot that implements the WeatherBot interface.
6. Implement the predict() method to return "HOT" if temperature is greater than 30; otherwise, return "MODERATE".
7. Create another class named RainBot that implements the WeatherBot interface.
8. Implement the predict() method to return "COLD" if temperature is less than 20; otherwise, return "WARM".
9. Create the main class and instantiate the Scanner class to get user input.
10. Read the temperature and bot type from the user.
11. Create the appropriate bot object based on the bot type.
12. Call the predict() method and display the prediction.
13. Stop the program.


## PROGRAM:
```
import java.util.*;

interface weather{
    void prediction(int temper);
}

class SunBot implements weather{
    public void prediction(int temper){
        if(temper>30){
            System.out.println("HOT");
        }else{
            System.out.println("MODERATE");
        }
    }
}

class RainBot implements weather{
    public void prediction(int temper){
        if(temper<20){
            System.out.println("COLD");
        }else{
            System.out.println("WARM");
        }
    }
}

class prog{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        
        int a=sc.nextInt();
        int b=sc.nextInt();
        
        if(b==1){
            SunBot obj=new SunBot();
            obj.prediction(a);
        }else{
            RainBot obj=new RainBot();
            obj.prediction(a);
        }
    }
}
```

## OUTPUT:
![alt text](image.png)


## RESULT:
Thus, the Java program to demonstrate the concept of interfaces using SunBot and RainBot was successfully executed and the expected output was obtained.