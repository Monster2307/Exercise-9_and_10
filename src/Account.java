public class Account {
    private String owner;
    private int balance;
    private String accountNumber;

    public Account(String owner, int balance, String accountNumber) {
        this.owner = owner;
        this.balance = balance;
        this.accountNumber = accountNumber;
    }

    public void transfer(int amount) throws NotEnoughMoneyException {
        if (amount > balance) {
            // This triggers custom error if there isn't enough money
            throw new NotEnoughMoneyException("Transfer failed: Insufficient funds.");
        }
        balance -= amount;
        System.out.println("Transfer of " + amount + " successful!");
    }

    public int getBalance() { return balance; }
    public void setBalance(int balance) { this.balance = balance; }
    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
}