//overriding
class Vehicle{ 
    void start(){
        System.out.println("vehicle starts");
    }
}
class Car extends Vehicle{
    void start(){
        System.out.println("Car starts with key");
    }
}
public class p31 {
    public static void main(String[] args) {
        Car c1=new Car();
        c1.start();
    }
}
