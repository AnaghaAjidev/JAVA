//overloading
class MathOp{
    int add(int a, int b){
        return a+b;
    }
    int add(int a, int b, int c){
        return a+b+c;
    }
}

public class p30 {
    public static void main(String[] args) {
        MathOp m=new MathOp();
        System.out.println("Sum of 2 nos:"+m.add(2, 6));
        System.out.println("Sum of 3 nos:"+m.add(5, 2, 5));
      
    }
}
