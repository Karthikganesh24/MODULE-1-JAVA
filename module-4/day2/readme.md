# Ex.No:4(B)  IMPLEMENT SOLID PRINCIPLES IN JAVA PROGRAM 

## QUESTION:
A smart city has a grid of sensors installed across various zones to monitor Air Quality (AQI).

There are multiple SmartControllers subscribed to this network. Each SmartController is responsible for a specific AQI range:

GreenZoneController: AQI < 100

AlertZoneController: AQI between 100 and 200

DangerZoneController: AQI > 200

When a sensor reports data, only the relevant controller(s) should be notified based on the AQI.

What Students Must Do:
Implement the Observer pattern

SensorNetwork = Subject

Each SmartController = Observer

Each controller decides if it should react to a reported AQI (based on range)

When SensorNetwork receives data, it notifies only relevant observers

Input Format:
First line: Integer n – number of AQI readings

Next n lines: Each line contains: SensorID AQI_value

Output Format:
For each AQI:

Sensor [SensorID] reports AQI: [value]
[Controller]: Taking appropriate action
...
Only relevant controllers should react to the AQI.

For example:

Input	Result
3
S1 75
S2 120
S3 250
Sensor S1 reports AQI: 75  
[GreenZoneController]: AQI is good at Sensor S1. No action needed.  
Sensor S2 reports AQI: 120  
[AlertZoneController]: Moderate AQI at Sensor S2. Send public health alert.  
Sensor S3 reports AQI: 250  
[DangerZoneController]: Critical AQI at Sensor S3! Trigger lockdown protocol.

## AIM:
To write and execute a Java program to demonstrate the Observer design pattern by implementing a SensorNetwork as a Subject and multiple SmartControllers as Observers to monitor Air Quality Index (AQI) values.

## ALGORITHM :
1. Start the program.
2. Import the necessary package java.util.
3. Create an interface named Observer with a method to update AQI information.
4. Create a class named SensorNetwork that acts as the Subject.
5. Maintain a list of observers in the SensorNetwork class.
6. Implement methods to register observers and notify them when new AQI data is received.
7. Create a class named GreenZoneController that reacts when AQI is less than 100.
8. Create a class named AlertZoneController that reacts when AQI is between 100 and 200.
9. Create a class named DangerZoneController that reacts when AQI is greater than 200.
10. Implement the observer method in each controller to check the AQI range and display the appropriate message.
11. In the main method, create a SensorNetwork object and register all three controllers.
12. Read the number of AQI readings and sensor details using the Scanner class.
13. Notify the registered observers whenever a sensor reports AQI data.
14. Display messages only from the relevant controllers.
15. Stop the program.



## PROGRAM:
 ```
import java.util.*;

interface Observer {
    void check(int aqi, String sensorId);
}

class GreenZoneController implements Observer {
    public void check(int aqi, String sensorId){
        if(aqi<100){
            System.out.println("Sensor "+sensorId+" reports AQI: "+aqi);
            System.out.println("[GreenZoneController]: AQI is good at Sensor "+sensorId+". No action needed. ");
        }
    }
}

class AlertZoneController implements Observer {
     public void check(int aqi, String sensorId){
         if(aqi>=100 && aqi<=200){
            System.out.println("Sensor "+sensorId+" reports AQI: "+aqi);
            System.out.println("[AlertZoneController]: Moderate AQI at Sensor "+sensorId+". Send public health alert.");
        }
     }
}

class DangerZoneController implements Observer {
     public void check(int aqi, String sensorId){
        if(aqi>200){
            System.out.println("Sensor "+sensorId+" reports AQI: "+aqi);
            System.out.println("[DangerZoneController]: Critical AQI at Sensor "+sensorId+"! Trigger lockdown protocol.");
        } 
     }
}

class SensorNetwork {
     Observer obs;
     public void receiveData(String id,int aqi){
         Observer obs;
         if(aqi<100){
             obs=new GreenZoneController();
             obs.check(aqi,id);
         }else if(aqi>=100 && aqi<=200){
             obs=new AlertZoneController();
             obs.check(aqi,id);
         }else if(aqi>200){
             obs=new DangerZoneController();
             obs.check(aqi,id);
         }
     }
}

public class prog {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SensorNetwork network = new SensorNetwork();

        int n = sc.nextInt(); 
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().split(" ");
            String id = parts[0];
            int aqi = Integer.parseInt(parts[1]);
            network.receiveData(id, aqi);
        }
    }
}

```

## OUTPUT:

![alt text](image.png)

## RESULT:
Thus, the Java program to implement the Observer design pattern using a SensorNetwork and multiple SmartControllers was successfully executed and the expected output was obtained.