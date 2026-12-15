package banking;


import java.util.Scanner;

public class BankSystem{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 1: Account selection
        System.out.println("===== BANKING SYSTEM =====");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.println("3. Salary Account");
        System.out.println("4. Fixed Deposit (FD)");
        System.out.println("5. Recurring Deposit (RD)");

        System.out.print("Select Account Type: ");
        int choice = sc.nextInt();

        // Step 2: Select interest rate
        double rate = 0;

        if (choice == 1) {
            rate = 3.0;
        } 
        else if (choice == 2) {
            rate = 0.0;
        } 
        else if (choice == 3) {
            rate = 3.0;
        } 
        else if (choice == 4) {
            rate = 6.0;
        } 
        else if (choice == 5) {
            rate = 6.0;
        } 
        else {
            System.out.println("Invalid Account Type!");
            sc.close();
            return;
        }

        System.out.println("Interest Rate: " + rate + "%");

        // Step 3: Get deposit amount
        System.out.print("Enter Deposit Amount: ");
        double principal = sc.nextDouble();

        // Step 4: Select duration
        System.out.println("Choose Duration:");
        System.out.println("1. Years");
        System.out.println("2. Months");

        System.out.print("Enter Choice: ");
        int durationChoice = sc.nextInt();

        double time = 0;

        if (durationChoice == 1) {
            System.out.print("Enter Years: ");
            time = sc.nextDouble();
        } 
        else if (durationChoice == 2) {
            System.out.print("Enter Months: ");
            double months = sc.nextDouble();
            time = months / 12.0;
        } 
        else {
            System.out.println("Invalid Duration!");
            sc.close();
            return;
        }

        // Step 5: Calculate Simple Interest
        double interest = (principal * rate * time) / 100;

        double totalAmount = principal + interest;

        // Step 6: Display result
        System.out.println("\n===== BANK RESULT =====");
        System.out.println("Principal Amount: " + principal);
        System.out.println("Interest Rate: " + rate + "%");
        System.out.println("Interest Amount: " + interest);
        System.out.println("Total Amount: " + totalAmount);

        sc.close();
    }
}
