import java.util.*;
public class p8{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int n=sc.nextInt();
        int temp=n;
        int rev=0;
        while(n>0)
        {
            int rem=n%10;
            rev=rev*10+rem;
            n=n/10;
        }
        if (temp==rev)
        System.out.println(temp+" is Palindrome");
        else
        System.out.println(temp+" is Not palindrome");
        sc.close();
    }
}