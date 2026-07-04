public class p17 {
   public static void main(String[] args) {
    int[] ar={10,20,30,10,40};
    for(int i=0;i<ar.length;i++)
    {
        for(int j=i+1;j<ar.length;j++)
        {
            if(ar[i] == ar[j])
                System.out.println("Duplicate:"+ar[i]);
        }
    }
    int key=30;
    for(int i=0;i<ar.length;i++)
    {
        if(ar[i]==key)
            System.out.println("Index="+i);
    }
   } 
}
