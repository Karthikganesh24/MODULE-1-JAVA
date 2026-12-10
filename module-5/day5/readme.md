# Ex.No:5(E) MULTITHREADING -SYNCHRONIZATION

## QUESTION:
Create a program that reads a thread name and a priority (1–10), sets that priority to a new thread, prints both values.

 Input:

Two lines: <threadName>, <priority>

 Output:

Thread <threadName> priority set to <priority>

For example:

Input	Result
Alpha
5
Thread Alpha priority is 5


## AIM:
To create a new thread in Java and dynamically set its name and priority using the setName() and setPriority() methods.

## ALGORITHM :
1. Import the java.util package.
2. Create a main class named prog.
3. Create a Scanner object to read input from the user.
4. Read the thread name.
5. Read the thread priority (1–10).
6. Create a new Thread object.
7. Set the thread name using the setName() method.
8. Set the thread priority using the setPriority() method.
9. Display the thread name and priority.


## PROGRAM:
 ```
import java.util.*;

class theradExample extends Thread{
    
}

class prog{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        
        String name=sc.next();
        int num=sc.nextInt();
        
        theradExample obj=new theradExample();
        
        obj.setName(name);
        obj.setPriority(num);
        
        System.out.println("Thread "+obj.getName()+" priority is "+obj.getPriority());
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:
Thus, the Java program was successfully executed to create a thread and set its name and priority dynamically using setName() and setPriority().