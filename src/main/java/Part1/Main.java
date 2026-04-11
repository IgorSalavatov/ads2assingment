package Part1;

public class Main {

    public static void main(String[] args) {

        BankSystem bank = new BankSystem();

        while (true) {

            System.out.println("\n1 Add account");
            System.out.println("2 Show accounts");
            System.out.println("3 Deposit");
            System.out.println("4 Withdraw");
            System.out.println("5 Add bill");
            System.out.println("6 Process bill");
            System.out.println("7 Request account");
            System.out.println("8 Process request");
            System.out.println("9 Last transaction");
            System.out.println("0 Exit");

            int choice = bank.sc.nextInt();

            if (choice == 1) bank.addAccount();
            if (choice == 2) bank.showAccounts();
            if (choice == 3) bank.deposit();
            if (choice == 4) bank.withdraw();
            if (choice == 5) bank.addBill();
            if (choice == 6) bank.processBill();
            if (choice == 7) bank.requestAccount();
            if (choice == 8) bank.processRequest();
            if (choice == 9) bank.showLastTransaction();

            if (choice == 0) break;
        }
    }
}