package Part3;

public class Main {

    public static void main(String[] args) {

        BankSystem bank = new BankSystem();

        while(true){

            System.out.println("\n1 Enter Bank");
            System.out.println("2 Enter ATM");
            System.out.println("3 Admin Area");
            System.out.println("4 Exit");

            int choice = bank.sc.nextInt();

            if(choice==1){

                System.out.println("1 Request account");
                System.out.println("2 Deposit");
                System.out.println("3 Withdraw");

                int c = bank.sc.nextInt();

                if(c==1) bank.requestAccount();
                if(c==2) bank.deposit();
                if(c==3) bank.withdraw();
            }

            if(choice==2){
                bank.atm();
            }

            if(choice==3){
                bank.admin();
            }

            if(choice==4){
                break;
            }
        }
    }
}