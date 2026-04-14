import java.util.Scanner; 
public class FeedbackAnalyzer { 
public static void main(String[] args) { 
Scanner input = new Scanner(System.in); 
System.out.print("How many feedback messages? "); 
int n = input.nextInt(); 
input.nextLine(); 
String[] feedback = new String[n]; 
for (int i = 0; i < n; i++) { 
System.out.print("Enter feedback " + (i + 1) + ": "); 
feedback[i] = input.nextLine(); 
} 
int goodCount = 0; 
int badCount = 0; 
for (int i = 0; i < feedback.length; i++) { 
String msg = feedback[i].toLowerCase(); 
if (msg.contains("good")) goodCount++; 
if (msg.contains("bad")) badCount++; 
} 
System.out.println("\n--- Feedback Summary ---"); 
System.out.println("Messages containing 'good': " + goodCount); 
System.out.println("Messages containing 'bad': " + badCount); 
System.out.println("\n--- All Feedback ---"); 
for (int i = 0; i < feedback.length; i++) { 
System.out.println((i + 1) + ". " + feedback[i]); 
} 
input.close(); 
} 
} 
