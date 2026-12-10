class Student
{
    String name = "John";
    int age = 20;
}
class StudentTest
{
    public static void main(String args[])
    {
        Student obj = new Student();

        System.out.println("Student Details");
        System.out.println("Name: " + obj.name);
        System.out.println("Age: " + obj.age);
    }
}