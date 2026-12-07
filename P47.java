import java.util.Scanner;
public class P47{
    public static int check(int n)
{int sum=0;
    for(int i=1;i<=n;i++)
    {
        if(i%2==1)
        {
             sum=sum+i;
        }


    }
    return sum;

    }

    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number n");
        int n=sc.nextInt();
        
        System.out.println(check(n));
         
       
    }
}