import java.util.Scanner;
public class P18 {
    public static void main(String[]args)
    {
    Scanner sc=new Scanner(System.in);
    System.out.println("enter a value of a and b");
    int a = sc.nextInt();
    int b=sc.nextInt();
    System.out.println("enter operator");
    char oper=sc.next().charAt(0);

    switch(oper) 
    {
        case '+' :
        System.out.println("addition is "+ (a+b));
        break;

        case '-':
        System.out.println("Substration"+(a-b));
        break;

        case'*':
        System.out.println("multiplication"+(a*b));
        break;

        case '/':
        System.out.println("division"+(a/b));
        break;

        default:
        System.out.println("Invalid");
        break;
    }

    
}
}
