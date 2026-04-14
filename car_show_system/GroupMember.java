/* GroupMember Class
stores and displays group member names and registration numbers. */

public class GroupMember {
    private String name;
    private String regNo;
    //Constructor
    public GroupMember(String name, String regNo) {
        this.name = name;
        this.regNo = regNo;
    }
    // displays group member details
    public void display() {
        System.out.println(name + "-" + regNo);
    }
}