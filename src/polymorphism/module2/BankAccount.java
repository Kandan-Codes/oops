package polymorphism.module2;

public abstract class BankAccount {

    private String accountHolderName;

    public BankAccount(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public abstract void deposit(long depositAmount);

    public abstract void withdraw(int withdrawAmount);

}
