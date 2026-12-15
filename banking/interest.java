package banking;


import java.util.Scanner;

public class interest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal: ");
        double p = sc.nextDouble();

        System.out.print("Enter Interest Rate: ");
        double r = sc.nextDouble();

        System.out.println("Choose Duration:");
        System.out.println("1. Years");
        System.out.println("2. Months");

        int choice = sc.nextInt();

        double time = 0;

        if (choice == 1) {

            System.out.print("Enter Years: ");
            time = sc.nextDouble();

        } 
        else if (choice == 2) {

            System.out.print("Enter Months: ");
            double months = sc.nextDouble();

            time = months / 12.0;

        } 
        else {

            System.out.println("Invalid Choice!");
            sc.close();
            return;
        }

        double interest = (p * r * time) / 100;

        double total = p + interest;

        System.out.println("Interest: " + interest);
        System.out.println("Total Amount: " + total);

        sc.close();
    }
}
