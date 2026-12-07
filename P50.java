import java.util.Scanner;
public class P50 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size of array");
        int size =sc.nextInt();
    
 int  number[]=new int[size];//this is array

 for(int i=0;i<size;i++)
 {
    System.out.println("enter element of array");
 number[i] =sc.nextInt();

 }
 System.out.println("enter value of x");
 int x=sc.nextInt();



 for(int i=0;i<number.length;i++)
 {

    if(number[i]==x)
{
    System.out.println("found index is"+i);
 }


    
    
    }
}
}
