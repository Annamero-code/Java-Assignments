package account;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.AbstractCollection;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class accountTest {

    private Account myAccount;
    @BeforeEach
    public void startWith(){
        myAccount = new Account();
    }
    @Test
    public void testThatIHaveAnAccount_AndBalanceIsZero() {
        assertEquals(0, myAccount.checkBalance());
    }

    @Test
    public void testThatIDeposit5k_BalanceIs5k(){
        myAccount.deposit(5000);
        assertEquals(5000,myAccount.checkBalance());
    }
    @Test
    public void testThatIDepositNegativeAmount_BalanceIsZero(){
        myAccount.deposit(-5000);
        assertEquals(0,myAccount.checkBalance());
    }
    @Test
    public void testThatIDeposit10k_BalanceIs3k(){
        myAccount.deposit(7000);
        myAccount.withdraw(4000);
        assertEquals(3000,myAccount.checkBalance());

    }
    @Test
    public void testThatIWithdraw5k_BalanceIsZero(){
        myAccount.withdraw(5000);
        assertEquals(0,myAccount.checkBalance());
    }

    @Test
    public void testThatIWithdrwNegativeAmount_BalanceIsZero(){
        myAccount.withdraw(-5000);
        assertEquals(0,myAccount.checkBalance());
    }

}
