# Ex.No:5(B) SERIALIZATION AND DESERIALIZATION 

## QUESTION:
Write a Java program to serialize a collection of objects (like ArrayList<Student>) into a file.

Input	Result
2
101
Alice
89.5
102
Bob
92.0
Students serialized successfully into: students.dat
Students deserialized successfully from: students.dat

Deserialized Students:
Student{id=101, name='Alice', marks=89.5}
Student{id=102, name='Bob', marks=92.0}

Answer:(penalty regime: 0 %)


## AIM:
To implement serialization and deserialization in Java by storing a collection of Student objects into a file and retrieving them using object streams.

## ALGORITHM :
1. Import the java.io and java.util packages.
2. Create a Student class that implements the Serializable interface.
3. Declare the student details: ID, name, and marks.
4. Create a constructor to initialize student details.
5. Override the toString() method to display student information.
6. Read the number of students and their details using Scanner.
7. Create an ArrayList to store Student objects.
8. Use ObjectOutputStream to serialize the ArrayList into students.dat.
9. Use ObjectInputStream to deserialize the objects from the file.
10. Display the deserialized student details.


## PROGRAM:
 ```
import java.io.*;
import java.util.*;

class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private double marks;

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', marks=" + marks + "}";
    }
}

public class StudentSerializationUserInput {

    public static void serializeStudents(List<Student> students, String fileName) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(students);
            System.out.println("Students serialized successfully into: " + fileName);
        } catch (IOException e) {
            System.out.println("Error during serialization: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Student> deserializeStudents(String fileName) {
        List<Student> students = null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            students = (List<Student>) ois.readObject();
            System.out.println("Students deserialized successfully from: " + fileName);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error during deserialization: " + e.getMessage());
        }
        return students;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        int n = sc.nextInt();
        sc.nextLine();
        for (int i=0;i<n;i++){
            int id=sc.nextInt();
            String name=sc.next();
            double mark=sc.nextDouble();
            Student obj=new Student(id,name,mark);
            students.add(obj);
        }
        
        String filename="students.dat";
        serializeStudents(students,filename);
        
        List<Student> list=deserializeStudents(filename);
        if (list!=null) {
            System.out.println("\nDeserialized Students:");
            for (Student s : list) {
                System.out.println(s.toString());
            }
        }

        sc.close();
    }
}

```


## OUTPUT:

![alt text](image.png)

## RESULT:
Thus, the Java program was successfully executed to serialize a collection of Student objects into a file and deserialize them using ObjectOutputStream and ObjectInputStream.