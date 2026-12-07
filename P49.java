import java.util.Scanner;
public class P49{
    public static void vote(int age)
{
    if(age>18)
    {
        System.out.println(" eligible");
       
    }
    else
    {
        System.out.println("not eligible");
      
    }

    }

    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter age ");
        int age=sc.nextInt();
        
       vote(age);
         
       
    }
}