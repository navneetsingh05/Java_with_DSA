package oops2_inheritance;

public class Car extends Vehicle{   //  car are  child class

    String color;

    void start(){
        super.start();
        System.out.println(this);
        System.out.println(this.model+" car is starting");
    }

    Car(){
        System.out.println("Car is being created");
    }
    public static void main(String[] args) {
        Car obj = new Car();
        obj.wheelsCount = 4;
        obj.model = "s11";
        obj.color ="Black";

        obj.start();
    }
}
