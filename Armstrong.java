import java.util.*;
public class Armstrong  
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int num = sc.nextInt();
        int temp = num;
        int sum = 0;
        int len = String.valueOf(num).length();
        while(num>0)
        {
            int rem = num%10;
            int arm = (int)Math.pow( rem, len);
            sum = sum+arm;
            num = num/10;
        }
        if(sum==temp)
        {
            System.out.println("Armstrong Number");
        }
        else
        {
            System.out.println("Not Armstrong number");
        }
    }
}
