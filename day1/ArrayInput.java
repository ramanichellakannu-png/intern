package day1;

import java.util.Scanner;

public class ArrayInput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int number = sc.nextInt();

        int[] nums = new int[number];

        System.out.println("Enter the elements of array:");

        for (int i = 0; i < number; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.println("Array elements are:");

        for (int i = 0; i < number; i++) {
            System.out.println(nums[i]);
        }

        sc.close();
    }
}
