package account;

import java.util.Scanner;

public class BankApp {
    static void main(){
        Scanner input = new Scanner(System.in);
        Bank myBank = new Bank();
        boolean exit = true;
        
        while (exit) {
            String bankMenu = """
                    
                    
                    Welcome to Access Bank!!
                    
                    Please choose an option from the menu:
                    1. Create an Account
                    2. Check Balance
                    3. Deposit Money
                    4. Withdraw Money
                    5. Transfer Money
                    6. Exit
                    """;
            
            System.out.println(bankMenu);
            String choice = input.nextLine();
            
            switch (choice) {
                case "1" -> {
                    System.out.println("Please enter your username");
                    String userName = input.nextLine();
                    
                    System.out.println("Please enter your pin");
                    int userPin = input.nextInt();
                    input.nextLine();
                    
                    Account tololaAccount = myBank.createAccount(userName, userPin);
                    System.out.println("Your account has been successfully created");
                    System.out.println("Your account number is " + tololaAccount.getAccountNumber());
                }
                
                case "2" -> {
                    int userPin = 0;
                    
                    System.out.println("Please enter your username");
                    String userName = input.nextLine();
                    
                    Account foundAccount = myBank.findAccount(userName);
                    
                    while (userPin != foundAccount.getPin()) {
                        try {
                            System.out.println("Please enter your pin");
                            userPin = input.nextInt();
                            input.nextLine();
                            
                            foundAccount.validatePin(userPin);
                            
                        } catch (IncorrectPinException pin) {
                            System.out.println(pin.getMessage());
                        }
                    }
                    int balance = myBank.checkBalance(foundAccount);
                    System.out.println("Your balance is " + balance);
                }
                
                case "3" -> {
                    System.out.println("Please enter your username");
                    String userName = input.nextLine();
                    
                    System.out.println("How much do you want to deposit?");
                    int amount = input.nextInt();
                    input.nextLine();
                    
                    Account foundAccount = myBank.findAccount(userName);
                    foundAccount.deposit(amount);
                    
                    System.out.println("You have successfully deposited " + amount + " into your account");
                }
                
                case "4" -> {
                    int userPin = 0;
                    
                    System.out.println("Please enter your username");
                    String userName = input.nextLine();
                    
                    System.out.println("How much do you want to withdraw?");
                    int amount = input.nextInt();
                    input.nextLine();
                    
                    Account foundAccount = myBank.findAccount(userName);
                    
                    while (userPin != foundAccount.getPin()) {
                        try {
                            System.out.println("Please enter your pin");
                            userPin = input.nextInt();
                            input.nextLine();
                            
                            foundAccount.validatePin(userPin);
                            
                        } catch (IncorrectPinException pin) {
                            System.out.println(pin.getMessage());
                        }
                    }
                    
                    try {
                        foundAccount.withdraw(amount, userPin);
                        System.out.println("You have successfully withdrawn " + amount);
                    } catch (InsufficientBalanceException balance){
                        System.out.println(balance.getMessage());
                    }
                }
                
                case "5" -> {
                    int userPin = 0;
                    System.out.println("Please enter the sender's username");
                    String userName = input.nextLine();
                    
                    Account foundAccount = myBank.findAccount(userName);
                    
                    while (userPin != foundAccount.getPin()) {
                        try {
                            System.out.println("Please enter your pin");
                            userPin = input.nextInt();
                            input.nextLine();
                            
                            foundAccount.validatePin(userPin);
                            
                        } catch (IncorrectPinException pin) {
                            System.out.println(pin.getMessage());
                        }
                    }
                    
                    System.out.println("Please enter the receiver's account number");
                    String receiversAccountNumber = input.nextLine();
                    
                    System.out.println("Please enter the amount to be transferred");
                    int amount = input.nextInt();
                    input.nextLine();
                    
                    try {
                        myBank.transferMoney(userName, receiversAccountNumber, amount, userPin);
                        System.out.println("Your money has been successfully transferred");
                    } catch (InsufficientBalanceException balance){
                        System.out.println(balance.getMessage());
                    }
                }
                
                case "6" -> {
                    exit = false;
                }
            }
        }
    }
}
