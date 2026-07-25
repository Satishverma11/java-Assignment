public class AverageOverloading {

    double average(int a, int b) {
        return (a + b) / 2.0;
    }

    double average(int a, int b, int c) {
        return (a + b + c) / 3.0;
    }

    public static void main(String[] args) {
        AverageOverloading obj = new AverageOverloading();

        System.out.println("Average of 10 and 20 = " + obj.average(10, 20));
        System.out.println("Average of 10, 20 and 30 = " + obj.average(10, 20, 30));
    }
}