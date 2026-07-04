import java.util.*;
public class p15 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter size of the array:");
        int n=sc.nextInt();
         int a[] = new int[n];
        System.out.println("Enter the array elements:");
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        int max=a[0],min=a[0];
        for(int i=0;i<n;i++)
        {
            if(a[i]>max)
            max=a[i];
        }
        System.out.println("Maximum of array elements:"+max);
         for(int i=0;i<n;i++)
        {
            if(a[i]<min)
            min=a[i];
        }
        System.out.println("Minimum of array elements:"+min);
        sc.close();
    }
}
