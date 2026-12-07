import java .util.Scanner;
class P46{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter 3 numbers");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        int z=average(a,b,c);
        System.out.println(z);

    }
    public static int average(int a,int b,int c)
    {
           int avg=(a+b+c)/3;
            return avg;
           
    }
    
}
