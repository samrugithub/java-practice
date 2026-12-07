import java.util.Scanner;
public class P42{
    public static int multiply(int n1, int n2)
    {
        int mul=n1*n2;
        return mul;
    }

    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter 2 number n1 and n2");
        int n1=sc.nextInt();
        int n2=sc.nextInt();

        
        int ans= multiply(n1,n2);
        System.out.println("multiplication is"+ ans);
    }
}