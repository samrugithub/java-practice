import java.util.*;
public class P56 {
    public static void main(String args[])
    {
        Scanner sc =new Scanner(System.in);
    System.out.println
    ("enter size");
    int size=sc.nextInt();
    String arr[]= new String[size];
    int tollength=0;

    System.out.println("enter element of array");

    for(int i=0;i<size;i++)
    {
        arr[i]=sc.next();
        tollength=tollength+arr[i].length();
    }

    System.out.println(tollength);
    
    }
    
}
