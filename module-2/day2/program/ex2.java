class Calculator
{
    int add(int a, int b)
    {
        return a + b;
    }
}

class Test
{
    public static void main(String args[])
    {
        Calculator obj = new Calculator();

        int result = obj.add(10, 20);

        System.out.println("Addition: " + result);
    }
}