public class AdditionUsingMethod {

    // Method to add two numbers
    static int add(int num1, int num2) {
        return num1 + num2;
    }

    public static void main(String[] args) {

        int number1 = 15;
        int number2 = 25;

        int sum = add(number1, number2);

        System.out.println("First Number  : " + number1);
        System.out.println("Second Number : " + number2);
        System.out.println("Addition      : " + sum);
    }
}