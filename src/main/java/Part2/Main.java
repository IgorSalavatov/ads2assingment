package Part2;

public class Main {

    public static void main(String[] args) {

        MyStack stack = new MyStack(3);

        stack.push(new BankAccount(1, "Ali", 100000));
        stack.push(new BankAccount(2, "Sara", 200000));
        stack.push(new BankAccount(3, "Oleg", 300000));

        System.out.println("All accounts in stack:");
        stack.display();

        System.out.println("\nTop account:");
        stack.peek().show();

        System.out.println("\nRemoving top account:");
        stack.pop().show();

        System.out.println("\nStack after pop:");
        stack.display();
    }
}