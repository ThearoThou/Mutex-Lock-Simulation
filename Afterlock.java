class Bank {

    static int balance = 0;

    public synchronized void deposit() {
        balance += 100;
    }

    public synchronized void withdraw() {
        balance -= 100;
    }

    public synchronized int getValue() {
        return balance;
    }

    public void run() {
        synchronized (Bank.class) {
            deposit();
            System.out.println(
                "Value for Thread after deposit " +
                Thread.currentThread().getName() + " " +
                getValue()
            );

            withdraw();
            System.out.println(
                "Value for Thread after withdraw " +
                Thread.currentThread().getName() + " " +
                getValue()
            );
        }
    }
}

public class Afterlock {
    public static void main(String[] args) throws InterruptedException {
        Bank bank = new Bank();

        Thread t1 = new Thread(bank::run, "Thread1");
        Thread t2 = new Thread(bank::run, "Thread2");
        Thread t3 = new Thread(bank::run, "Thread3");

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();
    }
}