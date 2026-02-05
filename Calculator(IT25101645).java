public class Calculator {
    public static void main(String[] args) {

    // 1. (3*4 + 5*7)^2

    int val1 = multiply(3, 4);
    int val2 = multiply(5, 7);

    int sum = add(val1, val2);

    int result1 = square(sum);

    System.out.println("Result 1: " + result1);

    // 2. (4 + 7)^2 + (8 + 3)^2

    int partA = add(4, 7);
    int squareA = square(partA);

    int partB = add(8, 3);
    int squareB = square(partB);

    int result2 = add(squareA, squareB);

    System.out.println("Result 2: " + result2);

    }
    public static int add(int num1, int num2) {
        return num1 + num2;
    }
    public static int multiply(int num1, int num2) {
        return num1 * num2;
    }
    public static int square(int num) {
        return num * num;
    }
}
