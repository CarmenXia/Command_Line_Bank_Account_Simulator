import java.math.BigDecimal;

public class Account {
    private int id;
    private String userName;
    private BigDecimal balance;

    public Account(int id, String userName, BigDecimal balance){
        this.id = id;
        this.userName = userName;
        this.balance = balance;
    }

    public int getId(){
        return this.id;
    }

    public String getName(){
        return this.userName;
    }

    public BigDecimal getBalance(){
        return this.balance;
    }

    public void setId(int id){
        this.id = id;
    }

    public void setUserName(String name){
        this.userName = name;
    }

    public void setBalance(BigDecimal value){
        this.balance = value;
    }
}
