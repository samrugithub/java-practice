import java.util.Scanner;
public class P44{
    public static int even(int n)
{
    if(n%2==0)
    {
        System.out.println("even");
        return 1;
    }
    
    else
    {
        System.out.println("odd");
        return 0;
    }
    

    }

    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number n");
        int n=sc.nextInt();
        
        even(n);
         
       
    }
}