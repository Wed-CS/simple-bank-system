package bankaccount;
/**
 *
 * @author wed
 */
import java.util.Scanner;
public class BankAccount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Please enter your account ID : ");
        int ID = scanner.nextInt();
        
        System.out.println("Please enter your initial Balance : ");
        double balance = scanner.nextDouble();
        
        Account acc = new Account(ID,balance);
        
        int e = 0;
        while(e!=4){
            System.out.println("\nSelect an operation: ");
            System.out.println("1 : Show your Balance.");
            System.out.println("2 : Deposit an amount.");
            System.out.println("3 : Withdraw an amount.");
            System.out.println("4 : To exit");
            System.out.println("Your choise : ");
            e = scanner.nextInt();
            if(e == 1){
                System.out.println("Your current balance is " + acc.getBalance());
            }    
            else if( e == 2){
                System.out.println("Please enter an amount to deposit");
                int d = scanner.nextInt(); 
                acc.deposit(d);
            }
            else if( e == 3){
                System.out.println("Enter the amount you want to withdraw: ");
                int w = scanner.nextInt(); 
                acc.debit(w);
            }
             else if( e == 4){
                break;
            }
        }
    }
}