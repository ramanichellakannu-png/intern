package day1;

import java.util.Scanner;

class parity2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary data: ");
        String data = sc.nextLine();

        System.out.println("1. Even Parity");
        System.out.println("2. Odd Parity");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        int count = 0;

        for (int i = 0; i < data.length(); i++) {
            if (data.charAt(i) == '1')
                count++;
        }

        int bit = 0;

        if (choice == 1) {
            bit = count % 2;
        } else if (choice == 2) {
            bit = (count % 2 == 0) ? 1 : 0;
        } else {
            System.out.println("Invalid choice");
            return;
        }

        System.out.println("Parity Bit = " + bit);
        System.out.println("Final Data = " + data + bit);
    }
}
