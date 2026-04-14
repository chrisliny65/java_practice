public class EncapsulationDmo { 
 
    static class StudentRecord { 
        private String name; 
        private int marks; // 0 to 100 only 
 
        public StudentRecord(String name) { 
            this.name = name; 
            this.marks = 0; 
        } 
 
        public void setMarks(int marks) { 
            if (marks >= 0 && marks <= 100) { 
                this.marks = marks; 
            } else { 
                System.out.println("Invalid marks. Must be 0–100."); 
            } 
        } 
 
        public int getMarks() { 
            return marks; 
        } 
 
        public String getGrade() { 
            if (marks >= 75)  
  return "A"; 
            if (marks >= 60)  
  return "B"; 
            if (marks >= 50)  
  return "C"; 
            if (marks >= 40)  
  return "D"; 
 
            return "F"; 
        } 
 
        public String summary() { 
            return "Student: " + name + ", Marks: " + marks + ", Grade: " + 
getGrade(); 
        } 
    } 
 
    public static void main(String[] args) { 
        StudentRecord r = new StudentRecord("Peter"); 
        r.setMarks(85); 
        System.out.println(r.summary()); 
 
        r.setMarks(140); // rejected 
        System.out.println(r.summary()); 
    } 
} 
 
