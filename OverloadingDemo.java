
class Calculator
{
    void add(int a, int b)
    {
        System.out.println("Sum of two numbers: " + (a + b));
    }

    void add(int a, int b, int c)
    {
        System.out.println("Sum of three numbers: " + (a + b + c));
    }
}

public class OverloadingDemo
{
    public static void main(String args[])
    {
        Calculator c1 = new Calculator();

        c1.add(10, 20);
        c1.add(10, 20, 30);
    }
}
