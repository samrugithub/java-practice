public class P28 {
    public static void main(String[]args)
    {
        for(int i=1;i<=100;i++)
        {
            if(i%3==0 && i%5==0)
            {
            System.out.println("fizzbuszz");

            }
            else if(i%3==0)
            {
                System.out.println("fizz");

            }
            else if(i%5==0)
            {
                System.out.println("buszz");
            }
            else{
                System.out.println(i);
            }
        }
    }
    
}
