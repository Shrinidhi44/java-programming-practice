import java.util.Arrays;

public class ArrayDemo
{
    public static void main(String[] args) 
    {
        //int arr[5]; wrong

        int arr[] = new int[5];
        System.out.println(arr);//Hash Value
        System.out.println(Arrays.toString(arr));//Default Value
        
        int arr1[] = {10,20,30};
        System.out.println(arr1);//Hash Value
        System.out.println(Arrays.toString(arr1));//Value Stored

    }

}
