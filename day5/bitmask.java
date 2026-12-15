package day5;

public class bitmask {

    public static void main(String[] args) {

        int n = 3;
        int mask = 0;

        for (int i = 0; i < n; i++) {

            mask = mask | (1 << i);

            System.out.println(mask);
        }

        System.out.println("Final mask: " + mask);
    }
}
