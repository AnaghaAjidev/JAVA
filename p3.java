import java.util.*;
public class p3 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a limit:");
        int n=sc.nextInt();
        int sum=0;
        for(int i=1;i<=n;i++)
        {
            if(i%2==0)
            {
                System.out.println(i);
                sum=sum+i;
            }
        }
        System.out.println("Sum="+sum);
         sc.close();
    }
}