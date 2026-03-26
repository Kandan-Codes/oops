package polymorphism.module2;

public class Main {
    public static void main(String[] args) {

        BankAccount savingsAccount = new SavingsAccount(78349023903L, "Manikandan", 20000L);
        savingsAccount.deposit(3000);
        savingsAccount.withdraw(1500);

    }
}
