import java.util.*;
public class p10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int n=sc.nextInt();
        int temp = n;
        int sum = 0;

        while (n > 0) {
            int d = n % 10;
            sum += d * d * d; 
            n /= 10;
        }
        if (sum == temp) {
            System.out.println(temp+" is an Armstrong Number");
        } else {
            System.out.println(temp+" is Not Armstrong");
        }
        sc.close();
    }
}