package day4;

public class DivideIntegers {

    public static int divide(int dividend, int divisor) {

        int count = 0;

        while (dividend >= divisor) {
            dividend = dividend - divisor;
            count++;
        }

        return count;
    }

    public static void main(String[] args) {

        System.out.println(divide(10, 3));
    }
}