public class Bitwise 
{
    public static void main(String[] args) 
    {
        // int x = 10;
        // int y = 6;
        // int z;
        // System.out.println("x AND y : "+(x&y));
        // System.out.println("x OR y : "+(x|y));
        // System.out.println("x XOR y : "+(x^y));
        // System.out.println("NOT x : "+(~x));
        // System.out.println("NOT y : "+(~y));
        // System.out.println();

        // System.out.println("Left Shift");
        // int a = 10;
        // System.out.println("shift by 1 : "+(a<<1));
        // System.out.println("Shift by 2 : "+(a<<2));
        // System.out.println("Shift by 3 : "+(a<<3));
        // System.out.println();

        // System.out.println("Right Shift(signed right shift)");
        // int b = 50;
        // System.out.println("shift by 1 : "+(b>>1));
        // System.out.println("Shift by 2 : "+(a>>2));
        // System.out.println("Shift by 3 : "+(a>>3));
        // System.out.println();
        

        // System.out.println("unsigned right shift");
        // int d = -10;
        // System.out.println("shift by 1 : "+(d>>>1));
        // System.out.println("Shift by 2 : "+(d>>>2));
        // System.out.println("Shift by 3 : "+(d>>>3));
        // System.out.println();

        System.out.println("Relational");
        int a = 10;
        int b = 20;

        System.out.println(a < b);   // true
        System.out.println(a > b);   // false
        System.out.println(a <= b);  // true
        System.out.println(a >= b);  // false
        System.out.println();

        System.out.println("Logical AND");
        int age = 25;
        System.out.println(age >= 18 && age <= 60);
        System.out.println();

        System.out.println("Logical OR");
        int ag = 65;
        System.out.println(ag < 18 || ag > 60);
        System.out.println();

        System.out.println("Logical NOT");
        boolean d = true;
        System.out.println(!d);
        System.out.println();
        

    }

    
}
