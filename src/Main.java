import assignment4_shapes.*;
import assignment5_vehicles.*;
import assignment6_employees.*;

public class Main {

    public static void main(String[] args) {


        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        Shape triangle = new Triangle(3, 4, 5);

        System.out.println("Circle Area: " + circle.area());
        System.out.println("Rectangle Area: " + rectangle.area());
        System.out.println("Triangle Area: " + triangle.area());


        Vehicle v = new Vehicle();
        Vehicle car = new Car();
        Vehicle bike = new Bike();

        v.start();
        car.start();
        bike.start();


        Payable salaried = new SalariedEmployee(600000);
        Payable contract = new ContractEmployee(500, 40);

        System.out.println("Salaried Employee Pay: " + salaried.calculatePay());
        System.out.println("Contract Employee Pay: " + contract.calculatePay());
    }
}
