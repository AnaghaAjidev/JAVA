class Student
{
    String name;
    int age;

    Student(String n, int a)
    {
        // name="Unknown"; default
        // age=0;
        name=n; //parameterized
        age=a;
    }
}

public class p24 {
    public static void main(String[] args)
    {
        Student s1=new Student("Anagha",21); 
        // s1.name="Anagha";
        // s1.age=25;
        System.out.println("Name:"+s1.name);
        System.out.println("Age:"+s1.age);
    }
}
