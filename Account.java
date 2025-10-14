package bankaccount;
/**
 *
 * @author wed
 */
public class Account {
    private int ID;
    private double balance;
    
    public Account(){
        
    }
    
    public Account(int ID, double balance){
        this.ID = ID;
        if (balance < 0)
            this.balance = 0;
        else
            this.balance = balance;
    }
    
    public int getID(){
        return ID;
    }
    
    public double getBalance(){
        return balance;
    }
    
    public void setID(int ID){
        this.ID = ID;
    }
    
    public void setBalance(double balance){
        this.balance = balance;
    }
    
    public void deposit(int d){
        setBalance(balance+d);
        System.out.println("Your updated balance is " + getBalance());
    }
    
    public void debit(int d){
        if(balance >= d){
            setBalance(balance-d);
            System.out.println("Your updated balance is " + getBalance());
        }
        else
            System.out.println("The debit amount exceeded account balance");
    }
}
