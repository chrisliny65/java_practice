import java.util.Scanner; 
public class ShoppingListSearch { 
public static void main(String[] args) { 
Scanner input = new Scanner(System.in); 
System.out.print("How many items do you want to add? "); 
int n = input.nextInt(); 
input.nextLine(); 
String[] items = new String[n]; 
for (int i = 0; i < n; i++) { 
System.out.print("Enter item " + (i + 1) + ": "); 
items[i] = input.nextLine(); 
} 
System.out.print("\nEnter an item to search: "); 
String search = input.nextLine(); 
boolean found = false; 
for (int i = 0; i < items.length; i++) { 
if (items[i].equalsIgnoreCase(search)) { 
found = true; 
break; 
} 
} 
System.out.println("\n--- Shopping List ---"); 
for (int i = 0; i < items.length; i++) { 
System.out.println((i + 1) + ". " + items[i]); 
} 
if (found) System.out.println("\nResult: Item FOUND in the list."); 
else System.out.println("\nResult: Item NOT found in the list."); 
input.close(); 
} 
} 