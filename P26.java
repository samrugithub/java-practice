import java.util.Scanner;
public class P26 {
   public static void main(String[]args)
   {
    Scanner sc =new Scanner(System.in);
    System.out.print("enter number");
    int n=sc.nextInt();
    int orig =n;
    int temp =n;
    int digits=0;
    int sum=0;
    //count digit

    while(temp!=0)
    {
        digits++;
        temp=temp/10;
    }

    //calculate of armstrong
    temp=n;
    while(temp!=0)
    {
        int digit =temp%10;
        sum=sum+(int)Math.pow(digit,digits);
        temp= temp/10;
    }

    if(sum==orig)
    {
        System.out.println("armstrong");
    }
    else
    {
        System.out.println(" not armstrong");

    }
   } 
}
