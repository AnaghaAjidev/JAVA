//abstraction
abstract class Animal 
{
    abstract void sound();
}

class Dog extends Animal
{
    void sound()
    {
        System.out.println("Dog barks");
    }
}

public class p25 {
    public static void main(String[] args) {
        Dog d1=new Dog();
        d1.sound();
    }
}
