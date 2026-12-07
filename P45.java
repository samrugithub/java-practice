import java.util.Scanner;
public class P45{
    public static int table(int n)
{
    int numbers;
   for(int i=1;i<=10;i++)
   {
    numbers=n*i;
    System.out.println(numbers);
   }
   return 1;
  
    

    }

    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number n");
        int n=sc.nextInt();
        

        
        table(n);
         
       
    }
}