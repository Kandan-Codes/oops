package polymorphism.module2;

public class SavingsAccount extends BankAccount {

    private final long ACCOUNT_NUMBER;
    private final String ACCOUNT_TYPE = "Saving Account";
    private double savingsAccountBalance;

    public SavingsAccount(long accountNumber, String accountHolderName, double savingsAccountBalance) {
        super(accountHolderName);
        this.ACCOUNT_NUMBER = accountNumber;
        this.savingsAccountBalance = savingsAccountBalance;
    }

    @Override
    public void deposit(long depositAmount) {
        this.savingsAccountBalance += depositAmount;
    }

    @Override
    public void withdraw(int withdrawAmount) {
        if(this.savingsAccountBalance - withdrawAmount < 100) {
            System.out.println("Balance Rs.100 is must required!");
        } else {
            this.savingsAccountBalance -= withdrawAmount;
            System.out.println(withdrawAmount + " was credited successfully from account number");
        }
    }

}
