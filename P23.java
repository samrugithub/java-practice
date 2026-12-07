import java.util.Scanner;
public class P23 {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter num");
        int n =sc.nextInt();
        int a,b; //we can also write int a=0, b=1;
         a=0 ; 
         b=1;
         for(int i=1;i<=n; i++)
         {
            System.out.println(a+" ");
            int c=a+b;
            a=b;
            b=c;
         }

        }
    
}
