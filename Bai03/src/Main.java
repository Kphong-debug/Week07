class BankAccount{
    private int balance;
    public BankAccount(int balance){
        this.balance = balance;
    }
    public synchronized void deposie(int amount){
        this.balance += amount;
    }

    public synchronized void withdraw(int amount){
        this.balance -= amount;
    }

    public int getBalance() {
        return balance;
    }
}
public class Main {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount(1000);
        Runnable run1 = new Runnable() {
            @Override
            public void run() {
                for (int i = 1; i <= 1000; i++) 
                    bankAccount.deposie(100);
            }
        };

        Runnable run2 = new Runnable() {
            @Override
            public void run() {
                for (int i = 1; i <= 1000; i++) 
                    bankAccount.withdraw(100);
            }
        };

        Thread thread1 = new Thread(run1);
        Thread thread2 = new Thread(run2);

        thread1.start();
        thread2.start();
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println(bankAccount.getBalance());
    }
}
