import java.util.*;
public class p18 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter name:");
        String s=sc.nextLine();
        System.out.println("Hello "+s);
        System.out.println("Enter a String:");
        sc.nextLine();
        String str=sc.nextLine();
        System.out.println(str.substring(0));
        String name="Anagha";
        System.out.println("Name:"+name);
        System.out.println("Length:"+name.length());
        sc.close();
    }
}
