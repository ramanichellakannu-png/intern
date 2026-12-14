package day4;


public class MaximumXOR {

    public static void main(String[] args) {

        int[] nums = {3, 10, 5, 25, 2, 8};

        int maxXor = 0;

        for (int i = 0; i < nums.length; i++) {

            for (int j = i + 1; j < nums.length; j++) {

                int xor = nums[i] ^ nums[j];

                if (xor > maxXor) {
                    maxXor = xor;
                }
            }
        }

        System.out.println(maxXor);
    }
}
