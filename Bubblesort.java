import java.util.*;
public class Bubblesort {

    public static void printArray(int a[])
    {
        for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i]+" ");
        }


    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size of array ");
        int size =sc.nextInt();
        System.out.println("enter element of array");
        int a[]=new int[size];
        for(int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();

        }

        for(int i=0;i<a.length-1;i++)
        {
           
            for(int j=0;j<a.length-i-1;j++)
            {
 if(a[j]>a[j+1])
 {
                int temp =a[j];
                a[j]= a[j+1];
                a[j+1]=temp;
 }
            }
        }

    printArray(a);

    }

    
    
}
