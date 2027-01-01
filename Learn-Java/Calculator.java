import java.util.*;
public class Calculator 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the two Numbers");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Menu Driven Calculator");
        System.out.println("**********************");
        System.out.println("ADD");
        System.out.println("SUB");
        System.out.println("MUL");
        System.out.println("DIV");
        System.out.println("REM");
        System.out.println("Enter the operation");
        String op = sc.next();
        switch(op.toUpperCase())
        {
            case "ADD'":
                System.out.println(a+b);
                break;

            case "SUB":
                System.out.println(a-b);
                break;

            case "DIV":
                System.out.println(a/b);
                break;

            case "MUL":
                System.out.println(a*b);
                break;

            case "REM":
                System.out.println(a%b);
                break;
        }

    }
    
}
