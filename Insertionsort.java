import java.util.*;
public class Insertionsort {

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

        for(int i=1;i<a.length;i++)
        {
 int current =a[i];
 int j=i-1;
 while(j>=0 && current<a[j])
    {a[j+1]=a[j];
    j--;
    }
 a[j+1]=current;
        }

          
    printArray(a);

    }

    
    
}

