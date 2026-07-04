//inheritance
class Employee{
    void work()
    {
        System.out.println("Workingg");
    }
}
class Manager extends Employee{
    void manage()
    {
        System.out.println("Managingg");
    }
}
public class p27 {
    public static void main(String[] args) {
        Manager m1=new Manager();
        m1.work();
        m1.manage();
    }
}
