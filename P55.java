import java.util.*;
public class P55{
    public static void main(String args[])
{
    Scanner sc=new Scanner(System.in);
    System.out.println("enter row and col size");
    int row=sc.nextInt();
    int col=sc.nextInt();
    int numbers[][]=new int[row][col];


    System.out.println("enter row and col elements");
    for(int i=0;i<row;i++)
    {
        for(int j=0;j<col;j++)
    {
        numbers[i][j]=sc.nextInt();
    }
    }

 System.out.println("enter value of x");
 int x=sc.nextInt();
 
 for(int i=0;i<row;i++)
    {
        for(int j=0;j<col;j++)
    {
        if(numbers[i][j]==x)
        {
            System.out.println(i+" "+j);
        }
    }
    }


}
}