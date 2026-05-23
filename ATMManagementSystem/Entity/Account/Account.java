package Entity.Account;
import Entity.ATMOperations.*;

public class Account extends ATMOperations{
    private double balance;
    public Account(){}
    public Account(double balance){
        this.balance=balance;
    }
    public void setBalance(double balance){
        this.balance=balance;
    }
    public double getBalance(){
        return balance;
    }
    public boolean getMoneyDiposite(double amount){
        if(amount>0)
        {
            balance+=amount;
            return true;
        }
        return false;
    }
    public boolean getMoneyWithdraw(double amount)
    {
        if(amount<balance && ((balance-amount)>=500) && amount>0)
        {
            balance-=amount;
            return true;
        }
        return false;
    }
}