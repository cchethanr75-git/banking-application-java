import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 10000;

        System.out.println("Welcome to Banking Project");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.println("Balance: " + balance);
        } else if (choice == 2) {
            System.out.print("Enter amount: ");
            balance += sc.nextDouble();
            System.out.println("New Balance: " + balance);
        } else if (choice == 3) {
            System.out.print("Enter amount: ");
            balance -= sc.nextDouble();
            System.out.println("New Balance: " + balance);
        } else {
            System.out.println("Invalid choice");
        }
    }
}
