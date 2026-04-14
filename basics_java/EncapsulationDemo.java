public class EncapsulationDemo { 
static class BankAccount { 
private double balance; 
public BankAccount(double initialBalance) { 
if (initialBalance < 0) initialBalance = 0; 
this.balance = initialBalance; 
        } 
 
        public void deposit(double amount) { 
            if (amount > 0) balance += amount; 
        } 
 
        public boolean withdraw(double amount) { 
            if (amount > 0 && amount <= balance) { 
                balance -= amount; 
                return true; 
            } 
            return false; 
        } 
 
        public double getBalance() { 
            return balance; 
        } 
    } 
 
    public static void main(String[] args) { 
        BankAccount acc = new BankAccount(1000); 
        acc.deposit(500); 
        System.out.println("Balance: " + acc.getBalance()); 
 
        boolean ok = acc.withdraw(2000); 
        System.out.println("Withdraw success? " + ok); 
        System.out.println("Balance: " + acc.getBalance()); 
    } 
} 
 
