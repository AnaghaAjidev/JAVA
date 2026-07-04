import java.util.*;
public class p14 {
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
        System.out.println("Array elements are:");
        int sum=0;
        for(int i=0;i<n;i++)
        {
            System.out.print(a[i]+" ");
            sum+=a[i];
        }
        System.out.println();
        System.out.println("Sum of array elements:"+sum);
  
        sc.close();
    }
}
