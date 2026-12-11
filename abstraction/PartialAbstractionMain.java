package abstraction;

import java.util.Scanner;

public class PartialAbstractionMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    }
}

abstract class ATM {
    public void insertCard() {
        System.out.println("Card Is Inserted...");
    }

    public void enterPin() {
        System.out.println("Pin is enter sucessfully");
    }

    public abstract void doTransaction();

    public void printReceipt() {
        System.out.println("Receipt is printed");
    }
}

class withdrawn extends ATM {

    @Override
    public void doTransaction() {
        // TODO Auto-generated method stub
        System.out.println("Withdrawn Completed");
    }

}

class deposite extends ATM {
    @Override
    public void doTransaction() {
        // TODO Auto-generated method stub
        System.out.println("Deposite Completed");
    }
}
