import java .util.Scanner;
class P48{
   
    public static void greater(int a,int b)
    {
          if(a>b)
          {
            System.out.println("a is greather");
          }
          else{
            System.out.println("bis freather");
          }
    }

     public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter 2 numbers");
        int a=sc.nextInt();
        int b=sc.nextInt();
       

        greater(a,b);


    }
    
}
