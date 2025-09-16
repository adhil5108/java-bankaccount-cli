import java.util.Scanner;

public class BankAccount {
    String owner;
    double balance;

    public BankAccount(String holder, double balance) {
        this.owner = holder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance = balance + amount;
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
        } else {
            System.out.println("insufficient balance");
        }
    }

    public void disbalance() {
        System.out.println(balance);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter account holder name");
        String name = sc.nextLine();

        System.out.println("enter initial deposit");
        double init = sc.nextDouble();

        BankAccount account = new BankAccount(name, init);
        boolean exit = false;

        while (exit == false) {
            System.out.println("choose a option");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check balance");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter amount to deposit:");
                    double depamo = sc.nextDouble();
                    account.deposit(depamo);
                    System.out.println("current balance :" +account.balance);

                    break;
                case 2:
                    System.out.println("Enter amount to withdraw:");
                    double withdrawamount = sc.nextDouble();
                    account.withdraw(withdrawamount);
                    System.out.println("current balance :" +account.balance);

                    break;
                case 3:
                    account.disbalance();
                    break;
                case 4:
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again!");

            };

        };
    }
}
