import java.util.Scanner;
public class P41{
    public static int addition(int n1, int n2)
    {
        int sum=n1+n2;
        return sum;
    }

    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter 2 number n1 and n2");
        int n1=sc.nextInt();
        int n2=sc.nextInt();

        
        int sum= addition(n1,n2);
        System.out.println("addition is"+ sum);
    }
}