package day1;
import java.util.Scanner;

class Parity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary data: ");
        String n = sc.nextLine();

        int count = 0;

        for (int i = 0; i < n.length(); i++) {
            if (n.charAt(i) == '1')
                count++;
        }

        if (count % 2 == 0)
            System.out.println("Even Parity");
        else
            System.out.println("Odd Parity");
    }
}