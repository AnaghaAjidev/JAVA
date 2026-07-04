class Area{ 
    void calculate(int a){
        System.out.println("Area of square:"+a*a);
    }

    void calculate(int l,int b){
        System.out.println("Area of rectangle:"+l*b);
    }
}
public class p32 {
    public static void main(String[] args) {
        Area a1=new Area();
        a1.calculate(2);
        a1.calculate(2,4);
    }
}


