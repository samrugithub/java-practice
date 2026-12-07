import java.util.Scanner;
public class P15 {
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter 3 numbers a,b,c");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        if((a>=b)&&(a>=c))
        {
            System.out.println("a is greather");

        }
       else if((b>=a)&&(b>=c))
        {
            System.out.println("b is greather");
        }
        else{
            System.out.println(" c is greather");
        }
    }
}
