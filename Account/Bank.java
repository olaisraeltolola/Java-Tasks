package Account;

import java.security.SecureRandom;
import java.util.ArrayList;

public class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();
    
    public Account createAccount(String userName, int userPin){
        Account tololaAccount = new Account(userName, userPin, generateAccountNumber());
        
        accounts.add(tololaAccount);
        return tololaAccount;
    }
    
    private String generateAccountNumber(){
        SecureRandom random= new SecureRandom();
        String accountNumber = "000";
        
        for (int counter = 1; counter <= 7; counter++){
            accountNumber += random.nextInt(10);
        }
        return accountNumber;
    }
    
    public ArrayList<Account> getAccounts() {
        return accounts;
    }
    
    public int getNumberOfAccounts(){
        return accounts.size();
    }
    
    public int checkBalance(Account account){
        return account.getBalance();
    }
    
    public Account findAccount(String accountDetail){
        Account foundAccount = null;
        for (Account account: accounts){
            if (account.getAccountNumber().equals(accountDetail)){
                foundAccount = account;
            }
            
            if (account.getUserName().equalsIgnoreCase(accountDetail)){
                foundAccount = account;
            }
        }
        return foundAccount;
    }
    
//    public Account findAccount(int userPin) {
//        Account foundAccount = null;
//        for (Account account : accounts) {
//            if (account.getPin() == userPin) {
//                foundAccount = account;
//            }
//        }
//        return foundAccount;
//    }
    
    public void removeAccount(String accountNumber) {
        for (int index = 0; index < accounts.size(); index++){
            if (accounts.get(index).getAccountNumber().equals(accountNumber)){
                accounts.remove(index);
                index--;
            }
        }
    }
    
    public void transferMoney(String senderName, String receiverAccount, int amount, int userPin) {
        for (Account foundAccount: accounts){
            if (foundAccount.getUserName().equalsIgnoreCase(senderName)){
                foundAccount.withdraw(amount, userPin);
            }
            
            if (foundAccount.getAccountNumber().equals(receiverAccount)){
                foundAccount.deposit(amount);
            }
        }
        if (findAccount(senderName) == null || findAccount(receiverAccount) == null){
            throw new IllegalArgumentException();
        }
    }
}
