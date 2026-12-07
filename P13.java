import java.util.Scanner;


public class P13{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter num");
        int n =sc.nextInt();
        int multiply = n<<1 ;
        int divide =n>>1;
        System.err.println( multiply + " " +divide);

    }
}