import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class TransactionManagement{
    private final List<Account> accounts = new ArrayList<>();
    private int currentAccountId = 1;
    private static final BigDecimal DEFAULT_BALANCE = BigDecimal.ZERO;

    public void createAccount(String accountName){
        Account account = new Account(currentAccountId, accountName, DEFAULT_BALANCE);
        currentAccountId += 1;
        accounts.add(account);
    }

    public void deposit(String accountName, BigDecimal value){
        Account targetAccount = findAccount(accountName);
        if (targetAccount == null){
            System.out.printf("Account %s does not exist%n", accountName);
            return;
        }
        if (value.compareTo(BigDecimal.ZERO) <= 0){
            System.out.println("Amount must be positive");
            return;
        }
        BigDecimal newBalance = value.add(targetAccount.getBalance());
        targetAccount.setBalance(newBalance);
        System.out.println("successfully create deposit transaction for user" + targetAccount.getName());
        System.out.println("New balance is:" + targetAccount.getBalance());
    }

    public void withdraw(String accountName, BigDecimal value){
        Account targetAccount = findAccount(accountName);
        if (value.compareTo(BigDecimal.ZERO) <=0){
            System.out.println("Amount must be positive");
            return;
        }
        if (targetAccount == null){
            System.out.printf("Account %s does not exist%n", accountName);
            return;
        }

        // check if the exist balance is smaller than the withdraw amount
        BigDecimal balance = targetAccount.getBalance();
        if (balance.compareTo(value) < 0){
            System.out.println("Balance is smaller than withdraw amount");
            return;
        }

        // execute the transaction
        BigDecimal newBalance = balance.subtract(value);
        targetAccount.setBalance(newBalance);
        System.out.println("successfully create withdraw transaction for user" + targetAccount.getName());
        System.out.println("New balance is:" + targetAccount.getBalance());
    }

    public void transfer(String from, String to, BigDecimal amount){
        Account fromAccount = findAccount(from);
        Account toAccount = findAccount(to);
        if (fromAccount == null){
            System.out.printf("Account %s does not exist%n", from);
            return;
        }

        if (toAccount == null){
            System.out.printf("Account %s does not exist%n", to);
            return;
        }
        BigDecimal fromBalance = fromAccount.getBalance();
        if (fromBalance.compareTo(amount) < 0){
            System.out.println("Balance is smaller than the amount to transfer");
            return;
        }
        BigDecimal toBalance = toAccount.getBalance();
        try{
            deposit(to, amount);
        }
        catch(Exception e){
            withdraw(to, amount);
            System.out.println("Something went wrong");
            return;
        }
        try{
            withdraw(from, amount);
        }
        catch (Exception e){
            deposit(from, amount);
            System.out.println("Something went wrong");
            return;
        }
        System.out.println("Transaction completed!");
    }

    private Account findAccount(String accountName){
        return accounts.stream().filter(
                account -> account.getName().equals(accountName)
        ).findFirst().orElse(null);
    }

}
