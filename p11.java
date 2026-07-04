public class p11 {
    public static void main(String[] args)
    {
        byte a=100;
        int max=128;
        byte x=127;
        x++;
        char b='A';
        float f= 1.16f;
        int c=9;
        double d=c; // widening casting(automatic)
        double e=7.78d;
        int g=(int)e; // narrowing casting(manual)
        System.out.println(e);
        System.out.println(g);
        System.out.println(c);
        System.out.println(d);
        System.out.println(b);
        System.out.println(x);
        System.out.println(f);
        System.out.println("a="+a);
        System.out.println("max="+max);

    }
}
