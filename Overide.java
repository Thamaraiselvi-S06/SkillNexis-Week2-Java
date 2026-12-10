
class Vehicle
{
    void start()
    {
        System.out.println("Vehicle is starting");
    }
}

class Car extends Vehicle
{
    @Override
    void start()
    {
        System.out.println("Car is starting");
    }
}

class Bike extends Vehicle
{
    @Override
    void start()
    {
        System.out.println("Bike is starting");
    }
}

public class Overide
{
    public static void main(String args[])
    {
        Car c1 = new Car();
        Bike b1 = new Bike();

        c1.start();
        b1.start();
    }
}
