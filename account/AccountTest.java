package account;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AccountTest {
    private Account tololaAccount;
    
    @BeforeEach
    public void setUp(){
        tololaAccount = new Account("Tolola", 1234, "10123293");
    }

    @Test
    public void testThatBalanceIsZeroWhenAccountIsCreated(){
        assertEquals(0, tololaAccount.getBalance());
    }
    
    @Test
    public void testThatBalanceIs5kWhen5kIsDeposited(){
        assertEquals(0, tololaAccount.getBalance());
        tololaAccount.deposit(5_000);
        assertEquals(5_000, tololaAccount.getBalance());
    }

    @Test
    public void testThatDeposit5kTwice_balanceIs10k(){
        assertEquals(0, tololaAccount.getBalance());
        tololaAccount.deposit(5_000);
        assertEquals(5_000, tololaAccount.getBalance());

        tololaAccount.deposit(5_000);
        assertEquals(10_000, tololaAccount.getBalance());
    }

    @Test
    public void testThatDepositMinus5k_balanceIsUnchanged(){
        assertEquals(0, tololaAccount.getBalance());
        tololaAccount.deposit(5_000);
        assertEquals(5_000, tololaAccount.getBalance());

        tololaAccount.deposit(-5_000);
        assertEquals(5_000, tololaAccount.getBalance());
    }

    @Test
    public void testThatDeposit5k_withdraw3k_balanceIs2k(){
        assertEquals(0, tololaAccount.getBalance());
        tololaAccount.deposit(5_000);
        assertEquals(5_000, tololaAccount.getBalance());

        tololaAccount.withdraw(3_000, 1234);
        assertEquals(2_000, tololaAccount.getBalance());
    }

    @Test
    public void testThatDeposit5k_withdraw10k_balanceIs5k_insufficientBalanceExceptionIsThrown(){
        assertEquals(0, tololaAccount.getBalance());
        tololaAccount.deposit(5_000);
        assertEquals(5_000, tololaAccount.getBalance());
        
        assertThrows(InsufficientBalanceException.class, () -> tololaAccount.withdraw(10_000, 1234));
    }

    @Test
    public void testThatDeposit5k_withdrawMinus10k_balanceIs5k(){
        assertEquals(0, tololaAccount.getBalance());
        tololaAccount.deposit(5_000);
        assertEquals(5_000, tololaAccount.getBalance());

        tololaAccount.withdraw(-10_000, 1234);
        assertEquals(5_000, tololaAccount.getBalance());
    }

    @Test
    public void testThatDeposit5k_withdraw2k_enterWrongPin_balanceIs5k_incorrectPinExceptionIsThrown(){
        assertEquals(0, tololaAccount.getBalance());
        tololaAccount.deposit(5_000);
        assertEquals(5_000, tololaAccount.getBalance());
        
        assertThrows(IncorrectPinException.class, () -> tololaAccount.withdraw(2_000, 2334));
    }

}
