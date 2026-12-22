package assignments;
import java.util.Scanner;
public class BankingTransactionSystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to the bank");

BankAccount b = new BankAccount();
        boolean continueTransaction = true;
        int choice = 1;
        while(continueTransaction){
            System.out.println("Bank Menu");
            System.out.println("Press 1 to check balance");
            System.out.println("Press 2 to Deposit money");
            System.out.println("Press 3 to withdraw money");
            System.out.println("Enter your choice");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Current balance = " + b.checkBalance());
                    break;
              case 2:
                    System.out.println("Enter deposit amount  " );
                  double depositAmount=  sc.nextDouble();
                    b.deposit(depositAmount);
                    break;
                    case 3:
                    System.out.println("Enter amount  to withdraw " );
                    double withdrawAmount = sc.nextDouble();
                    b.withdraw(withdrawAmount);
                    break;
                   default:
                    System.out.println("Invalid choice Please enter 1, 2 or 3");
                   
            }
            System.out.print("Do you want to continue? (true/ false)");
            continueTransaction = sc.nextBoolean();
        }
        System.out.println("Thankyou for using this bank");
        sc.close();
        }
    }
class BankAccount{
    private double balance =5000;
    public double checkBalance(){
        return balance;
    }
    public void deposit(double amount){
        if(amount<=0){
            System.out.println("Invalid deposit");
            return;
            
        }
        balance = balance + amount;
        System.out.println(amount + "Deposited successfully");
        
    }
    public void withdraw(double amount)
	{
		if(amount<=0)
		{
			System.out.println(" Invalid withdrawal amount");
		
		}
		else if(amount>balance)
		{
			System.out.println(" Insufficient Balance");
		}
		else
		{
			balance = balance-amount;
			System.out.println(amount + " withdrawn successfully");
		}
	}
}

//
//Welcome to the bank
//Bank Menu
//Press 1 to check balance
//Press 2 to Deposit money
//Press 3 to withdraw money
//Enter your choice
//1
//Current balance = 5000.0
//Do you want to continue? (true/ false)true
//Bank Menu
//Press 1 to check balance
//Press 2 to Deposit money
//Press 3 to withdraw money
//Enter your choice
//2
//Enter deposit amount  
//4000
//4000.0Deposited successfully
//Do you want to continue? (true/ false)true
//Bank Menu
//Press 1 to check balance
//Press 2 to Deposit money
//Press 3 to withdraw money
//Enter your choice
//3
//Enter amount  to withdraw 
//90000
// Insufficient Balance
//Do you want to continue? (true/ false)true
//Bank Menu
//Press 1 to check balance
//Press 2 to Deposit money
//Press 3 to withdraw money
//Enter your choice
//3
//Enter amount  to withdraw 
//6000
//6000.0 withdrawn successfully
//Do you want to continue? (true/ false)true
//Bank Menu
//Press 1 to check balance
//Press 2 to Deposit money
//Press 3 to withdraw money
//Enter your choice
//1
//Current balance = 3000.0
//Do you want to continue? (true/ false)true
//Bank Menu
//Press 1 to check balance
//Press 2 to Deposit money
//Press 3 to withdraw money
//Enter your choice
//3
//Enter amount  to withdraw 
//2000
//2000.0 withdrawn successfully
//Do you want to continue? (true/ false)true
//Bank Menu
//Press 1 to check balance
//Press 2 to Deposit money
//Press 3 to withdraw money
//Enter your choice
//1
//Current balance = 1000.0
//Do you want to continue? (true/ false)true
//Bank Menu
//Press 1 to check balance
//Press 2 to Deposit money
//Press 3 to withdraw money
//Enter your choice
//3
//Enter amount  to withdraw 
//900
//900.0 withdrawn successfully
//Do you want to continue? (true/ false)true
//Bank Menu
//Press 1 to check balance
//Press 2 to Deposit money
//Press 3 to withdraw money
//Enter your choice
//1
//Current balance = 100.0
//Do you want to continue? (true/ false)true
//Bank Menu
//Press 1 to check balance
//Press 2 to Deposit money
//Press 3 to withdraw money
//Enter your choice
//3
//Enter amount  to withdraw 
//100
//100.0 withdrawn successfully
//Do you want to continue? (true/ false)true
//Bank Menu
//Press 1 to check balance
//Press 2 to Deposit money
//Press 3 to withdraw money
//Enter your choice
//1
//Current balance = 0.0
//Do you want to continue? (true/ false)true
//Bank Menu
//Press 1 to check balance
//Press 2 to Deposit money
//Press 3 to withdraw money
//Enter your choice
//3
//Enter amount  to withdraw 
//1
// Insufficient Balance
//Do you want to continue? (true/ false)true
//Bank Menu
//Press 1 to check balance
//Press 2 to Deposit money
//Press 3 to withdraw money
//Enter your choice
//2
//Enter deposit amount  
//40000
//40000.0Deposited successfully
//Do you want to continue? (true/ false)true
//Bank Menu
//Press 1 to check balance
//Press 2 to Deposit money
//Press 3 to withdraw money
//Enter your choice
//1
//Current balance = 40000.0
//Do you want to continue? (true/ false)
