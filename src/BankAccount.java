import java.util.Scanner;

public class BankAccount {

    public static void main(String[] args) {
        String accountHolder;
        int accountNumber = 1001;
        double balance = 0;
        int option;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter you Name");
        accountHolder = sc.next();
        System.out.println("Welcome " + accountHolder + " with account Number: " + accountNumber);
        do {
            System.out.println("Bank Menu: ");
            System.out.println("What you want to do? Please select from below options.");
            System.out.println("""
                    1. Deposit
                    2. Withdraw
                    3. Check Balance
                    0. Exit
                    """);
            option = sc.nextInt();
            switch (option) {
                case 1:
                    System.out.println("Enter the amount you want to deposit");
                    double deposit = sc.nextDouble();
                    if (deposit > 0) {
                        balance = balance + deposit;
                        System.out.println(deposit + " credited to your account. current balance is: " + balance);
                    } else System.out.println("The amount you entered is Invalid");
                    break;
                case 2:
                    System.out.println("Enter the amount you want to withdraw");
                    double withdraw = sc.nextDouble();
                    if (withdraw <= 0)
                        System.out.println("Please enter amount greater than 0");
                    else if (withdraw > balance)
                        System.out.println("You have insufficient amount");
                    else {
                        balance = balance - withdraw;
                        System.out.println(withdraw + " debited from your account. current balance is: " + balance);
                    }
                    break;
                case 3:
                    System.out.println("Your current balance is: " + balance);
                    break;
                case 0:
                    System.out.println("You logged of successfully. Thank you for banking with us.");
                    break;
                default:
                    System.out.println("Invalid Input. Please Enter valid Input.");
                    break;
            }
        } while (option != 0);
        sc.close();
    }
}
