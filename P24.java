import java.util.Scanner;
public class P24 {
    
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter num");
        int n =sc.nextInt();
        int count=0;
        for(int i=0;i<=n;i++)
        {
            if(n%i==0)
            {
                count++;
            }
        }
        if(count==2)
        {
            System.out.println("prime");
        }
        else
        {
            System.out.println(" not prime");
        }
        

    }
}
