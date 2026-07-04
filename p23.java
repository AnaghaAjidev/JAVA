public class p23
{
    public static void main(String[] args)
    {
        String str="Java is easy";
        int count=1;
        String str1="";
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i) == ' ')
                count++;
        }
        System.out.println("Word count:"+count);
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i) != ' ')
                str1=str1+str.charAt(i);
        }
        System.out.println("String after removing spaces:"+str1);
    }
}