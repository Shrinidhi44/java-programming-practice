import java.util.*;
public class Conditional
{
    public static void main(String[] args)
    {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter your age : ");
        // int age = sc.nextInt();
        // System.out.println("Citizenship:true or flase");
        // boolean citizen = sc.nextBoolean();
        // if(age>=18)
        // {
        //     System.out.println("Eligible to vote");
        // }
        // else
        // {
        //     System.out.println("Not eligible to vote");

        // }
        // System.out.println("else if");
        // if(age>=18)
        // {
        //     System.out.println("Eligible to vote");
        // }
        // else if(age<18 && age>0)
        // {
        //     System.out.println("Not eligible to vote");
        // }
        // else
        // {
        //     System.out.println("Invalid");

        // }

        // System.out.println("Nested if");

        // if(age>=18)
        // {
        //     if(citizen)
        //     {
        //         System.out.println("Eligible");
        //     }
        //     else
        //     {
        //         System.out.println("Not eligible");
        //     }
        // }
        // else
        // {
        //     System.out.println("age less than 18");
        // }

        System.out.println("Switch case");

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the day number 1 to 7 : ");
        int day = sc.nextInt();

        switch (day)
        {
            case 1:
                System.out.println("Monday");
                break;
            
            case 2:
                System.out.println("Tuesday");
                break;

             case 3:
                System.out.println("Wednesday");
                break;

             case 4:
                System.out.println("Thursday");
                break;

             case 5:
                System.out.println("Friday");
                break;

             case 6:
                System.out.println("Saturday");
                break;

             case 7:
                System.out.println("Sunday");
                break;

            default:
                System.out.println("Invalid");
        }

        // System.out.println("Voting code using switch");
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter your age : ");
        // int age = sc.nextInt();

        // String result = age >=18? "Yes":"No";//turnary operator

        // switch (result)
        // {
        //     case "Yes":
        //         System.out.println("eligible");
        //         break;
            
        //     case "No":
        //         System.out.println("not eligible");
        //         break;

        //     default:
        //         System.out.println("Invalid");
        // }

        // System.out.println("Combine conditions using logical operators");

        // int age = 25;
        // boolean citizen = true;

        // if(age >= 18 && citizen)
        // {
        //     System.out.println("eligible");
        // }
        // else
        // {
        //     System.out.println("Not eligible");
        // }

    }
} 
    
