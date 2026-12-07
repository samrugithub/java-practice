import java.util.Scanner;
public class P30 {
    
    public static void main(String[]args)
    {

        Scanner sc=new Scanner(System.in);
        int[]a =new int[3];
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
