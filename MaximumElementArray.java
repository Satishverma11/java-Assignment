public class MaximumElementArray {

    public static void main(String[] args) {

        int[] numbers = {15, 45, 78, 23, 99, 12};

        int max = numbers[0];

        for (int i = 1; i < numbers.length; i++) {

            if (numbers[i] > max) {

                max = numbers[i];
            }
        }

        System.out.println("Maximum Element = " + max);
    }
}