package polymorphism.module2;

import org.omg.CORBA.Current;

public class CurrentAccount extends BankAccount {

    private final long ACCOUNT_NUMBER;
    private final String ACCOUNT_TYPE = "Current Account";
    private double currentAccountTypeBalance;

    public CurrentAccount(long accountNumber, String accountHolderName, double balance) {
        super(accountHolderName);
        this.ACCOUNT_NUMBER = accountNumber;
        currentAccountTypeBalance = balance;
    }

    @Override
    public void deposit(long depositAmount) {
       this.currentAccountTypeBalance += depositAmount;
        System.out.println(depositAmount + " was debited successfully to your account");
    }

    @Override
    public void withdraw(int withdrawAmount) {
        if(this.currentAccountTypeBalance - withdrawAmount < 50000) {
            System.out.println("Insufficient amount!");
        } else {
            this.currentAccountTypeBalance -= withdrawAmount;
            System.out.println(withdrawAmount + " was credited successfully from your account");
        }
    }
}
