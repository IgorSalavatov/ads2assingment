package Part1;

import java.util.*;

public class BankSystem {

    LinkedList<BankAccount> accounts = new LinkedList<>();
    Stack<String> history = new Stack<>();
    Queue<String> billQueue = new LinkedList<>();
    Queue<BankAccount> accountRequests = new LinkedList<>();

    Scanner sc = new Scanner(System.in);

    public void addAccount() {

        System.out.print("Account number: ");
        int num = sc.nextInt();
        sc.nextLine();

        System.out.print("Username: ");
        String user = sc.nextLine();

        System.out.print("Balance: ");
        double bal = sc.nextDouble();

        accounts.add(new BankAccount(num, user, bal));

        System.out.println("Account added");
    }

    public void showAccounts() {

        for (BankAccount a : accounts) {
            System.out.println(a.username + " - Balance: " + a.balance);
        }
    }

    public void deposit() {

        sc.nextLine();
        System.out.print("Username: ");
        String user = sc.nextLine();

        for (BankAccount a : accounts) {
            if (a.username.equals(user)) {

                System.out.print("Deposit: ");
                double money = sc.nextDouble();

                a.balance += money;

                history.push("Deposit " + money + " to " + user);

                System.out.println("New balance: " + a.balance);
            }
        }
    }

    public void withdraw() {

        sc.nextLine();
        System.out.print("Username: ");
        String user = sc.nextLine();

        for (BankAccount a : accounts) {
            if (a.username.equals(user)) {

                System.out.print("Withdraw: ");
                double money = sc.nextDouble();

                a.balance -= money;

                history.push("Withdraw " + money + " from " + user);

                System.out.println("New balance: " + a.balance);
            }
        }
    }

    public void addBill() {

        sc.nextLine();
        System.out.print("Bill name: ");
        String bill = sc.nextLine();

        billQueue.add(bill);

        System.out.println("Added: " + bill);
    }

    public void processBill() {

        if (!billQueue.isEmpty()) {
            System.out.println("Processing: " + billQueue.poll());
        }
    }

    public void requestAccount() {

        sc.nextLine();

        System.out.print("Username: ");
        String user = sc.nextLine();

        accountRequests.add(new BankAccount(0, user, 0));

        System.out.println("Request added");
    }

    public void processRequest() {

        if (!accountRequests.isEmpty()) {

            BankAccount acc = accountRequests.poll();
            accounts.add(acc);

            System.out.println("Account created for " + acc.username);
        }
    }

    public void showLastTransaction() {

        if (!history.isEmpty()) {
            System.out.println("Last transaction: " + history.peek());
        }
    }
}