# Ex.No:5(D) THREAD PRIORITY

## QUESTION:
Write a java program for set the priority and name of the current thread.Consider two threads t1 and t2

Note : Read the threadname from the User

set the priority as 4 for t1 and set the priority as 2 for t2

For example:

Input	Result
First Thread
Second Thread
Thread[First Thread,4,main]
Thread[Second Thread,2,main]


## AIM:
To create two threads in Java and set their names and priorities using the setName() and setPriority() methods.

## ALGORITHM :
1. Import the java.util package.
2. Create a main class named prog.
3. Create a Scanner object to read input from the user.
4. Read the names for two threads.
5. Create two thread objects, t1 and t2.
6. Set the name of t1 and t2 using the setName() method.
7. Set the priority of t1 to 4 using setPriority().
8. Set the priority of t2 to 2 using setPriority().
9. Display both thread details using System.out.println().


## PROGRAM:
 ```
import java.util.*;

class Threadexample extends Thread{
    
}

class prog{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        
        Threadexample obj1=new Threadexample();
        Threadexample obj2=new Threadexample();
        
        String name=sc.nextLine();
        
        String nam=sc.nextLine();
        
        obj1.setName(name);
        obj1.setPriority(4);
        
        obj2.setName(nam);
        obj2.setPriority(2);
        
        System.out.println(obj1);
        System.out.println(obj2);
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:
Thus, the Java program was successfully executed to set the names and priorities of two threads using the setName() and setPriority() methods.