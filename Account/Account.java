package Account;

public class Account {
    private int balance;;
    private int pin;
    private String userName;
    private String accountNumber;

    public int getBalance() {
        return balance;
    }

    public Account(String userName, int userPin, String accountNumber){
        this.userName = userName;
        this.pin = userPin;
        this.accountNumber = accountNumber;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getUserName(){
        return userName;
    }
    
    public int getPin() {
        return pin;
    }
    
    public void deposit(int amount) {
        if (amount > 0) balance += amount;
    }

    public void withdraw(int amount, int userPin) {
        if (amount <= balance && amount > 0 && userPin == pin)
            balance -= amount;
    }

}
