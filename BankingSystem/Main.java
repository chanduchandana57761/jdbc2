package BankingSystem;
public class Main {

    public static void main(String[] args) {

        SavingsAccount s1 = new SavingsAccount(
            101, "Chandana", 10000
        );

        CurrentAccount c1 = new CurrentAccount(
            102, "Rahul", 20000
        );

        BankAccountDAO dao = new BankAccountDAO();

        dao.insertAccount(s1, "Savings");
        dao.insertAccount(c1, "Current");

        System.out.println("\nSavings Interest: " + s1.calculateInterest());

        System.out.println("Current Interest: " + c1.calculateInterest());

        System.out.println("\nDeposit:");

        dao.deposit(101, 2000);

        System.out.println("\nWithdraw:");

        dao.withdraw(102, 5000);

        System.out.println("\nAccount Details:");

        dao.searchAccount(101);
        dao.searchAccount(102);
    }
}