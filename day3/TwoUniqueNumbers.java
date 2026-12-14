package day3;
public class TwoUniqueNumbers {

    public static void main(String[] args) {

        int[] arr = {2, 4, 7, 9, 2, 4};

        int xor = 0;

        // Step 1
        for (int num : arr) {
            xor ^= num;
        }

        // Step 2
        int mask = xor & -xor;

        int num1 = 0;
        int num2 = 0;

        // Step 3 and 4
        for (int num : arr) {

            if ((num & mask) != 0) {
                num1 ^= num;
            } else {
                num2 ^= num;
            }
        }

        System.out.println(num1);
        System.out.println(num2);
    }
}