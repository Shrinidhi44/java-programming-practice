/*
class Debug1 {
    public static void main(String[] args) {

        int a = 10;
        int b = 5

        IO.println("Sum: " + a + b);

        int result = a / 0;

        String name = null;
        IO.println(name.length());

        int[] numbers = {10, 20, 30};
        IO.println(numbers[5]);

        int length = 10;
        int width = 5;
        int area = length + width;

        IO.println("Area: " + area);
    }
}
*/

class AllErorr {

    // Class name & file name fixing
    public static void main(String[] args) {

        int a = 10;
        int b = 5;
        // Fixing syntax error: semicolon was missing

        System.out.println("Sum: " + (a + b));
        // Logical error fixed:
        // "Sum: " + a + b gives "Sum: 105" because of string concatenation.
        // (a + b) gives the correct result: 15.

        int result = a / b;
        // Exception fixed:
        // ArithmeticException: / by zero
        // Changed b from 0 to 5.

        String name = "abc";
        // NullPointerException fixed:
        // String name = null;
        // name.length() causes NullPointerException.

        System.out.println(name.length());

        int[] numbers = {10, 20, 30};

        System.out.println(numbers[2]);
        // ArrayIndexOutOfBoundsException fixed:
        // Index 5 is outside the array.
        // Valid indexes are 0, 1, and 2.

        int length = 10;
        int width = 5;

        int area = length * width;
        // Logical error fixed:
        // Area = length × width, not length + width.

        System.out.println("Area: " + area);
    }
}
