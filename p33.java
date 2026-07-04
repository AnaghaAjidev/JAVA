//overriding with multiple child class
class Payment{ 
    void pay(){
        System.out.println("Pay the money");
    }
}
class CreditCard extends Payment{
    void pay(){
        System.out.println("Payment by Credit card");
    }
}
class UPI extends Payment{
    void pay(){
        System.out.println("Payment by UPI");
    }
}
class Cash extends Payment{
     void pay(){
        System.out.println("Payment by Cash");
    }
}
public class p33 {
    public static void main(String[] args) {
        CreditCard c1=new CreditCard();
        UPI u1=new UPI();
        Cash c=new Cash();

        c1.pay();
        u1.pay();
        c.pay();
    }
}

