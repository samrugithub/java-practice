import java.util.Scanner;
public class P52 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size of array");
        int size =sc.nextInt();
        int rang []=new int[size];
       
       
        //input

        System.out.println("enter element of array");
        for(int i=0;i<size;i++)
        {
            rang[i]=sc.nextInt();

            
        }

        //for maximum number
 int max=Integer.MIN_VALUE;
 
        for(int i=0;i<size;i++)
        {
           
            if(rang[i]>max)
            {
            max=rang[i];
            }

        }
        System.out.println("Maxium number is"+ max);



         //for minimum number


         int min=Integer.MAX_VALUE;
        for(int i=0;i<size;i++)
        {
            
            if(rang[i]<min)
            {
            min=rang[i];
            }

        }
        System.out.println("Minimum number is"+ min);



    }
    
}



