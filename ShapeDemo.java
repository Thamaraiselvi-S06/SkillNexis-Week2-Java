
interface Shape
{
    void area();
    void perimeter();
}

class Circle implements Shape
{
    double radius = 5;

    public void area()
    {
        double a = 3.14 * radius * radius;
        System.out.println("Area: " + a);
    }

    public void perimeter()
    {
        double p = 2 * 3.14 * radius;
        System.out.println("Perimeter: " + p);
    }
}

public class ShapeDemo
{
    public static void main(String args[])
    {
        Circle c1 = new Circle();

        c1.area();
        c1.perimeter();
    }
}
