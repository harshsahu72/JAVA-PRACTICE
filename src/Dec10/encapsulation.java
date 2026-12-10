
package Dec10;

class Student {
    private int rollNo;
    private String name;

    // Setter methods
    public void setRollNo(int r) {
        rollNo = r;
    }

    public void setName(String n) {
        name = n;
    }

    // Getter methods
    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }
}

public class encapsulation {
    public static void main(String[] args) {

        Student s = new Student();

        s.setRollNo(101);
        s.setName("Harsh");

        System.out.println("Roll No: " + s.getRollNo());
        System.out.println("Name: " + s.getName());
    }
}
