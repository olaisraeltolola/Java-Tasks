package account;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {
    private Bank myBank;
    
    @BeforeEach
    public void setUp(){
        myBank = new Bank();
    }
    @Test
    public void testThatAnAccountIsCreated(){
        assertEquals(0, myBank.getNumberOfAccounts());
        myBank.createAccount("Tolola", 1234);
        assertEquals(1, myBank.getNumberOfAccounts());
    }
    
    @Test
    public void testThatAnAccountIsCreated_theBalanceIsZero(){
        Account tololaAccount = myBank.createAccount("Tolola", 1234);
        assertEquals(0, tololaAccount.getBalance());
    }
    
    @Test
    public void testThatTheBalanceIsZero_500IsDepositedBalanceIs500(){
        Account tololaAccount = myBank.createAccount("Tolola", 1234);
        assertEquals(0, tololaAccount.getBalance());
        
        tololaAccount.deposit(500);
        assertEquals(500, tololaAccount.getBalance());
    }
    
    @Test
    public void testThatAnAccountIsFoundByItsAccountNumber(){
        Account tololaAccount = myBank.createAccount("Tolola", 1234);
        String accountNumber = tololaAccount.getAccountNumber();
        
        Account foundAccount = myBank.findAccount(accountNumber);
        assertEquals(accountNumber, foundAccount.getAccountNumber());
    }
    
    @Test
    public void testThatTwoAccountsDontHaveTheSameAccountNumber(){
        Account tololaAccount = myBank.createAccount("Tolola", 1234);
        Account chizzyAccount = myBank.createAccount("Chizzy", 1010);
        
        assertNotEquals(tololaAccount.getAccountNumber(), chizzyAccount.getAccountNumber());
    }
    
    @Test
    public void testThatAnAccountThatDoesNotExistIsNotFound(){
        Account tololaAccount = myBank.createAccount("Tolola", 1234);
        String accountNumber = tololaAccount.getAccountNumber();
        
        Account foundAccount = myBank.findAccount("1284237476");
        assertNull(foundAccount);
    }
    
    @Test
    public void testThatTwoAccountsAreCreated_oneAccountIsRemoved_thereIsOnlyOneAccount(){
        assertEquals(0, myBank.getNumberOfAccounts());
        Account tololaAccount = myBank.createAccount("Tolola", 1234);
        Account chizzyAccount = myBank.createAccount("Chizzy", 1010);
        
        assertEquals(2, myBank.getNumberOfAccounts());
        
        myBank.removeAccount(chizzyAccount.getAccountNumber());
        assertEquals(1, myBank.getNumberOfAccounts());
        
        assertNull(myBank.findAccount(chizzyAccount.getAccountNumber()));
    }
    
    @Test
    public void testThatTwoAccountsAreCreated_oneAccountIsRemoved_theRemovedAccountIsRemoved_nothingChanges(){
        assertEquals(0, myBank.getNumberOfAccounts());
        Account tololaAccount = myBank.createAccount("Tolola", 1234);
        Account chizzyAccount = myBank.createAccount("Chizzy", 1010);
        
        assertEquals(2, myBank.getNumberOfAccounts());
        
        myBank.removeAccount(chizzyAccount.getAccountNumber());
        assertEquals(1, myBank.getNumberOfAccounts());
        
        assertNull(myBank.findAccount(chizzyAccount.getAccountNumber()));
        
        myBank.removeAccount(chizzyAccount.getAccountNumber());
        assertEquals(1, myBank.getNumberOfAccounts());
    }
    
    @Test
    public void testThatAnAccountTransfersMoneyToAnotherAccount_theOtherAccountReceivesTheMoney(){
        Account tololaAccount = myBank.createAccount("Tolola", 1234);
        Account chizzyAccount = myBank.createAccount("Chizzy", 1010);
        
        tololaAccount.deposit(1000);
        
        myBank.transferMoney(tololaAccount.getAccountNumber(), chizzyAccount.getAccountNumber(), 300, 1234);
        
        assertEquals(700, tololaAccount.getBalance());
        assertEquals(300, chizzyAccount.getBalance());
    }
    
    @Test
    public void testThatAnAccountTransfersMoneyToAnAccountThatDoesNotExist_AnExceptionIsThrown(){
        Account tololaAccount = myBank.createAccount("Tolola", 1234);
        Account chizzyAccount = myBank.createAccount("Chizzy", 1010);
        
        tololaAccount.deposit(1000);
        
        assertThrows(IllegalArgumentException.class, () -> {
            myBank.transferMoney(tololaAccount.getAccountNumber(), "1234567890", 300, 1234);
        });
    }
}
