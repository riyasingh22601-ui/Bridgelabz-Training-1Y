package BankAccountSimulation;

public class Bank implements Runnable {
    private String accountName;
    private String accountType;
    private double balance;

    public Bank(String accountName, String accountType, double balance) {
        this.accountName = accountName;
        this.accountType = accountType;
        this.balance = balance;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            try {
                System.out.println("User name:" + accountName);
                System.out.println("Account Type:" + accountType);
                System.out.println("Checking Balance(" + i + ")....");
                System.out.println("Current Balance is " + balance);
                System.out.println(".................................");
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
