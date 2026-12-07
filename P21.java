import java.util.Scanner;
public class P21{
    public static void main(String[]args)
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter number");
        int num=sc.nextInt();
        int original=num;
        int ans=0;
        int rem;
        while(num!=0)
        {
            rem=num%10;
            num=num/10;
            if(ans>Integer.MAX_VALUE/10 ||ans<Integer.MIN_VALUE/10)
            {System.out.println(0);
            return ;
        }
         
            ans=ans*10+rem;

        }
        //System.out.println(ans);
        if(original==ans)
        {
            System.out.println("palindrome");
        }
        else
        {
            System.out.println("not palindrome");
        }


    }
    
}
