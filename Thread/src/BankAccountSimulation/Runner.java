package BankAccountSimulation;

public class Runner {
    public static void main(String[] args) {
        Bank premiumUser= new Bank("Michael", "Premium", 3500000.50);
        Bank regularUser= new Bank("Riya", "Regular", 8500000.50);
        Bank basicUser= new Bank("Max", "Basic", 2000);

        Thread t1=new Thread(premiumUser);
        Thread t2=new Thread(regularUser);
        Thread t3=new Thread(basicUser);

        t1.setPriority(10);
        t2.setPriority(5);
        t3.setPriority(1);

        t1.start();
        t2.start();
        t3.start();
    }
}
