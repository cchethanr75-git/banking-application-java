import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 1000;
        ArrayList<String> history = new ArrayList<>();

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        while (true) {
            System.out.println("\nWelcome " + name);
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Balance: " + balance);
            } else if (choice == 2) {
                System.out.print("Amount: ");
                double amt = sc.nextDouble();
                balance += amt;
                history.add("Deposited: " + amt);
                System.out.println("Deposit successful");
            } else if (choice == 3) {
                System.out.print("Amount: ");
                double amt = sc.nextDouble();
                if (amt <= balance) {
                    balance -= amt;
                    history.add("Withdrawn: " + amt);
                    System.out.println("Withdraw successful");
                } else {
                    System.out.println("Insufficient balance");
                }
            } else if (choice == 4) {
                System.out.println(history);
            } else if (choice == 5) {
                break;
            }
        }
        sc.close();
    }
}
