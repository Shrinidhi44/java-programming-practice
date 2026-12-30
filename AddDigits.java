public class AddDigits 
{
    public static void main(String[] args) 
    {
        int n = 482;
        int dig = 482%10;//dig = 2
        int temp = n/10;//temp = 48

        int dig2 = temp%10;// dig2 = 8
        int temp2 = temp/10;//temp2 = 4

        int dig3 = temp2%10;//dig3 = 4

        System.out.println("Addition of Digits : "+(dig+dig2+dig3));
        
    }
    
}
