import java.util.Scanner; 
public class MobileMoneyTracker { 
public static void main(String[] args) { 
Scanner input = new Scanner(System.in); 
System.out.print("Enter number of transactions: "); 
int n = input.nextInt(); 
input.nextLine(); 
String[] senders = new String[n]; 
double[] amounts = new double[n]; 
for (int i = 0; i < n; i++) { 
System.out.print("Enter sender name for transaction " + (i + 1) + 
": "); 
senders[i] = input.nextLine(); 
System.out.print("Enter amount sent by " + senders[i] + ": "); 
amounts[i] = input.nextDouble(); 
input.nextLine(); 
} 
double total = 0; 
double max = amounts[0]; 
int maxIndex = 0; 
for (int i = 0; i < n; i++) { 
total += amounts[i]; 
if (amounts[i] > max) { 
max = amounts[i]; 
maxIndex = i; 
} 
} 
System.out.println("\n--- Transaction Report ---"); 
for (int i = 0; i < n; i++) { 
System.out.println((i + 1) + ". " + senders[i] + " sent " + 
amounts[i]); 
} 
System.out.println("\nTotal amount received: " + total); 
System.out.println("Highest transaction: " + senders[maxIndex] + " 
sent " + max); 
input.close(); 
} 
} 
