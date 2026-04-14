public class AttendanceRegister { 
    
public static void main(String[] args) { 
Scanner input = new Scanner(System.in); 
System.out.print("Enter number of students: "); 
int n = input.nextInt(); 
input.nextLine(); // clear buffer 
String[] names = new String[n]; 
char[] status = new char[n]; 
for (int i = 0; i < n; i++) { 
System.out.print("Enter student name " + (i + 1) + ": "); 
names[i] = input.nextLine(); 
System.out.print("Enter status for " + names[i] + " (P/A): "); 
status[i] = input.next().toUpperCase().charAt(0); 
input.nextLine(); // clear buffer after next() 
} 
int presentCount = 0; 
int absentCount = 0; 
System.out.println("\n--- Attendance Report ---"); 
for (int i = 0; i < n; i++) { 
System.out.println((i + 1) + ". " + names[i] + " - " + 
status[i]); 
} 
if (status[i] == 'P') presentCount++; 
else if (status[i] == 'A') absentCount++; 
System.out.println("\nTotal Present: " + presentCount); 
System.out.println("Total Absent: " + absentCount); 
input.close(); 
} 
} 
