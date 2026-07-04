//abstraction
abstract class Bank{
    abstract void interest();
}
class SBI extends Bank
{
    void interest()
    {
        System.out.println("Bank has interest rate");
    }
}
public class p28 {
    public static void main(String[] args) {
        SBI s=new SBI();
        s.interest();
    }
}
