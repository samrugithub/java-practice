import java.util.*;
public class Selectionsort {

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
 int smallest =i;
            for(int j=i+1;j<a.length;j++)
            {
              if(a[smallest]>a[j])
{
               smallest =j;
}
            }

            int temp=a[smallest];
            a[smallest]=a[i];
            a[i]=temp;
        }

    printArray(a);

    }

    
    
}

