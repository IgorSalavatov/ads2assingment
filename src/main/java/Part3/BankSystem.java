package Part3;

import java.util.*;

public class BankSystem {

    LinkedList<BankAccount> accounts = new LinkedList<>();
    Stack<String> history = new Stack<>();
    Queue<BankAccount> accountRequests = new LinkedList<>();
    Queue<String> billQueue = new LinkedList<>();

    Scanner sc = new Scanner(System.in);

    public BankAccount findAccount(String name) {
        for (BankAccount a : accounts) {
            if (a.username.equals(name)) return a;
        }
        return null;
    }

    public void requestAccount() {
        System.out.print("Enter username: ");
        String name = sc.next();
        accountRequests.add(new BankAccount(name,0));
        System.out.println("Request sent");
    }

    public void deposit() {
        System.out.print("Username: ");
        String name = sc.next();

        BankAccount acc = findAccount(name);

        if(acc!=null){
            System.out.print("Amount: ");
            double m = sc.nextDouble();

            acc.balance += m;
            history.push("Deposit "+m+" to "+name);

            System.out.println("New balance "+acc.balance);
        }
    }

    public void withdraw() {
        System.out.print("Username: ");
        String name = sc.next();

        BankAccount acc = findAccount(name);

        if(acc!=null){
            System.out.print("Amount: ");
            double m = sc.nextDouble();

            acc.balance -= m;
            history.push("Withdraw "+m+" from "+name);

            System.out.println("New balance "+acc.balance);
        }
    }

    public void atm() {

        System.out.print("Username: ");
        String name = sc.next();

        BankAccount acc = findAccount(name);

        if(acc!=null){
            System.out.println("Balance: "+acc.balance);

            System.out.print("Withdraw: ");
            double m = sc.nextDouble();

            acc.balance -= m;
        }
    }

    public void admin() {

        System.out.println("Requests:");

        for(BankAccount r:accountRequests){
            System.out.println(r.username);
        }

        if(!accountRequests.isEmpty()){
            BankAccount a = accountRequests.poll();
            accounts.add(a);
            System.out.println("Account approved: "+a.username);
        }
    }

}