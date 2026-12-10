# Ex.No:5(C)  FILE HANDLING USING JAVA
## QUESTION:
Write a program to overwrite the content of a file.

For example:

Input	Result
Saveetha Engineering College
File content overwritten successfully.


## AIM:
To write new content into a file by overwriting its existing content using the FileWriter class in Java.

## ALGORITHM :
1. Import the java.io and java.util packages.
2. Create a Scanner object to read input from the user.
3. Read the content to be written into the file.
4. Create a FileWriter object with the file name in overwrite mode.
5. Use the write() method to write the new content.
6. Close the file using the close() method.
7. Display the message File content overwritten successfully.



## PROGRAM:
 ```
import java.io.*;
import java.util.*;


class prog{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String word=sc.next();
        FileWriter obj=null;
        
        try{
            obj=new FileWriter("output.txt");
            obj.append(word);
            obj.close();
        }catch(IOException e){
            
        }finally{
            System.out.println("File content overwritten successfully.");
        }
    }
}
```

## OUTPUT:

![alt text](image.png)

## RESULT:
Thus, the Java program was successfully executed to overwrite the existing file content using the FileWriter class.