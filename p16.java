import java.util.*;
public class p16 {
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
        for(int i=n-1;i>=0;i--)
        {
            System.out.print(a[i]+" ");
        }

        sc.close();
    }
}