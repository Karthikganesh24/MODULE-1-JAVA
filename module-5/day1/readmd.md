# Ex.No:5(A) INPUTSTREAMREADER 

## QUESTION:
Write a Java program to write characters to a file using FileWriter.

Input	Result
sample.txt
welcome
File written successfully.
Answer:(penalty regime: 0 %)


## AIM:
To write character data into a file using the FileWriter class in Java.

## ALGORITHM :
1. Import the java.io and java.util packages.
2. Create a Scanner object to read input from the user.
3. Read the file name and text to be written.
4. Create a FileWriter object with the given file name.
5. Use the write() method to write the text into the file.
6. Close the file using the close() method.
7. Display the message File written successfully.	


## PROGRAM:
 ```
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class WriteFileUsingFileWriter {
    public static void main(String[] args)throws IOException {
        Scanner sc=new Scanner(System.in);
        
        String value=sc.next();
        String text=sc.next();
        
        FileWriter file=new FileWriter(value);
        
        file.write(text);

        System.out.println("File written successfully.");
        
        file.close();
    }
}

```

## OUTPUT:

![alt text](image.png)

## RESULT:
Thus, the Java program was successfully executed to write character data into a file using the FileWriter class.