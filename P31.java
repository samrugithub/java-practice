import java.util.Scanner;
public class P31{
    
    public static void main(String[]args)
    {
                Scanner sc=new Scanner(System.in);

System.out.println("enter size");
int size =sc.nextInt();

        
        int[]a =new int[size];
        for(int i=0;i<a.length;i++)
        {
            System.out.println("enter number");
            a[i]=sc.nextInt();
        }

        System.out.println("array numbers are");

        for(int i=0;i<a.length;i++)
        {
            System.out.println(a[i]);
        }
    }
}
