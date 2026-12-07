import java.util.*;
public class P54 {
public static void main(String args[])
{
    Scanner sc=new Scanner(System.in);
    System.out.println("enter row and col size");
    int row=sc.nextInt();
int col=sc.nextInt();
int number[ ][ ]=new int[row][col];

//input

System.out.println("enter row and col element");
for(int i=0;i<row;i++)
{
    for(int j=0;j<col;j++)
    {

        number[i][j]=sc.nextInt();
    }
}


for(int i=0;i<row;i++)
{
    for(int j=0;j<col;j++)
    {

System.out.print( number[i][j]+" ");
    }
    System.out.println();
}






}    
}
