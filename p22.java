import java.util.Scanner;

public class p22 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string:");
        String str=sc.nextLine();
        str = str.toLowerCase(); 
        int count=0,c=0;
        for(int i=0;i<str.length();i++)
        {
            char ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
            {
                count++;
            }
        }
        for(int i=0;i<str.length();i++)
        {
            char ch=str.charAt(i);
            if(ch!='a' && ch!='e' && ch!='i'&& ch!='o' && ch!='u')
            {
                c++;
            }
        }
        System.out.println("Vowels ="+count);
        System.out.println("Consonants ="+c);
        sc.close();
    }
}
