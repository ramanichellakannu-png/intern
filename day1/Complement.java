package day1;

import java.util.Scanner;

class Complement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary: ");
        String n = sc.nextLine();

        String result = ""; 

        for (int i = 0; i < n.length(); i++) {
            if (n.charAt(i) == '0')
                result += "1";
            else
                result += "0";
        }

        System.out.println("1's Complement: " + result);
    }
}