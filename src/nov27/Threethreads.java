
package nov27;

class BankAccount {
    int balance = 5000;
    int withdrawnAmount = 0;
    boolean transactionSuccessful = false;

    synchronized void checkBalance() {
        System.out.println("Available Balance: " + balance);
    }

    synchronized void withdraw(int amount) {
        try {
            if (amount > balance) {
                throw new Exception("Insufficient Balance! Available: " + balance);
            }

            if (amount <= 0) {
                throw new Exception("Invalid Withdrawal Amount!");
            }

            balance -= amount;
            withdrawnAmount = amount;
            transactionSuccessful = true;

            System.out.println("Withdrawal of " + amount +
                    " successful.");
            System.out.println("Remaining Balance: " + balance);

        } catch (Exception e) {
            System.out.println("Transaction Failed: " + e.getMessage());
        }
    }

    synchronized void printReceipt() {
        System.out.println("\n------ TRANSACTION RECEIPT ------");

        if (transactionSuccessful) {
            System.out.println("Withdrawn Amount: " + withdrawnAmount);
            System.out.println("Remaining Balance: " + balance);
            System.out.println("Status: Successful");
        } else {
            System.out.println("Status: Failed");
            System.out.println("Available Balance: " + balance);
        }

        System.out.println("---------------------------------");
    }
}

public class Threethreads {

    public static void main(String[] args) {

        BankAccount acc = new BankAccount();

        // Thread 1: Check Balance
        Thread t1 = new Thread() {
            public void run() {
                try {
                    Thread.sleep(1000);
                    acc.checkBalance();
                } catch (InterruptedException e) {
                    System.out.println(e);
                }
            }
        };

        // Thread 2: Withdraw Money
        Thread t2 = new Thread() {
            public void run() {
                try {
                    Thread.sleep(1000);
                    acc.withdraw(3000);
                } catch (InterruptedException e) {
                    System.out.println(e);
                }
            }
        };

        // Thread 3: Print Receipt
        Thread t3 = new Thread() {
            public void run() {
                try {
                    Thread.sleep(1000);
                    acc.printReceipt();
                } catch (InterruptedException e) {
                    System.out.println(e);
                }
            }
        };

        // Start all threads
        t1.start();
        t2.start();
        t3.start();

        // Wait for all threads
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}
