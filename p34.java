import java.util.*;
public class p34{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        while(true)
        {
        System.out.println("Enter your choice:");
        int ch=sc.nextInt();
        switch(ch)
        {
            case 1: System.out.println("You selected Tea");
                break;
            case 2: System.out.println("You selected Coffee");
                break;
            case 3: System.out.println("You selected Juice");
                break;
            default: System.out.println("Invalid choice");
        }
        sc.close();
    }
    }
}