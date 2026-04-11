package Part2;

public class MyStack {

    private BankAccount[] arr;
    private int capacity;
    private int top;

    public MyStack(int cap) {
        capacity = cap;
        arr = new BankAccount[capacity];
        top = -1;
    }

    public void push(BankAccount acc) {

        if (top == capacity - 1) {
            System.out.println("Stack Overflow");
            return;
        }

        arr[++top] = acc;
    }

    public BankAccount pop() {

        if (top == -1) {
            System.out.println("Stack Underflow");
            return null;
        }

        return arr[top--];
    }

    public BankAccount peek() {

        if (top == -1) {
            System.out.println("Stack is Empty");
            return null;
        }

        return arr[top];
    }

    public void display() {

        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }

        for (int i = top; i >= 0; i--) {
            arr[i].show();
        }
    }
}