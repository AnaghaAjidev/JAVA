import java.util.*;
public class p19 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // System.out.println("Enter a String:");
        // String str=sc.nextLine();
        // System.out.println(str.substring(0));
        // System.out.println(str.substring(0,5));
        // System.out.println(str.toUpperCase());
        // System.out.println(str.toLowerCase());
        String a="Java";
        String b="Java";
        String c="  Welcome to Java ";
        System.out.println(a.equals(b));
        System.out.println(c.indexOf("Java"));
        System.out.println("Before:[" + c + "]");
        System.out.println("After:[" + c.trim() + "]");
        String fname="Anagha";
        String lname="Ajidev";
        System.out.println(fname+" "+lname);
        String x="10";
        int y=20;
        String z=x+y;
        System.out.println(z);
        System.out.println("Welcome \n\t to \n \'Java \'");
        System.out.println("File Loc: C:\\Users\\Program Files");
        sc.close();

    }
}
