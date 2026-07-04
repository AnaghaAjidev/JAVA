//encapsulation
class Student{
    private String name; //hidden data

    public void setName(String n){ //setter method
        name=n;
    }

    public String getName(){ //getter method
        return name;
    }
}

public class p29 {
    public static void main(String[] args) {
        Student s1=new Student();
        s1.setName("Anagha");
        System.out.println(s1.getName());
    }
}
