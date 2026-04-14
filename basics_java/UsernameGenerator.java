import java.util.Scanner; 
public class UsernameGenerator { 
public static void main(String[] args) { 
Scanner input = new Scanner(System.in); 
System.out.print("Enter number of users: "); 
int n = input.nextInt(); 
input.nextLine(); 
String[] fullNames = new String[n]; 
String[] usernames = new String[n]; 
for (int i = 0; i < n; i++) { 
System.out.print("Enter full name for user " + (i + 1) + ": "); 
fullNames[i] = input.nextLine().trim(); 
// split by one or more spaces 
String[] parts = fullNames[i].split("\\s+");  
String firstName = parts[0].toLowerCase(); 
String lastName = parts[parts.length - 1].toLowerCase(); 
usernames[i] = firstName + "." + lastName; 
} 
System.out.println("\n--- Generated Usernames ---"); 
for (int i = 0; i < n; i++) { 
System.out.println((i + 1) + ". Full Name: " + fullNames[i]); 
System.out.println("   Username: " + usernames[i]); 
} 
input.close();
}
}