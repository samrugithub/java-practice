import java.util.Scanner;
public class P16{
    public static void main(String[]args)
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter marks");
        int m = sc.nextInt();
        if(m>=90&& m<=100)
        {
            System.out.println("A");
        }
        else if(m>=80)
        {
            System.out.println("B");
        }
        else if(m>=60)
        {
            System.out.println("c");
        }
        else if(m>=50)
        {
            System.out.println("D");
        }
        else 
        {
            System.out.println("fail");
        }
    }
}