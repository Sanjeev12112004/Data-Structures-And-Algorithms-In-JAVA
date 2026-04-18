/* Copy Constructor */

public class OOPS5 {

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Sanjeev";
        s1.roll = 456;
        s1.password = "asdf";
        s1.marks[0] = 100;
        s1.marks[1] = 90;
        s1.marks[2] = 80;

        Student s2 = new Student(s1);
        s2.password = "xyz";
        s1.marks[2] = 100;// This will change the marks of s1 as well but logically it seems not happen.

        for (int i = 0; i < 3; i++) {
            System.out.println(s2.marks[i]);
        }

    }
}

class Student {

    String name;
    int roll;
    String password;
    int marks[];

    // SHALLOW copy constructor
    // Student(Student s1) {
    //     marks = new int[3];
    //     this.name = s1.name;
    //     this.roll = s1.roll;
    //     this.marks = s1.marks;// copy array yaha reference copy hua hai esiliye upar copy hone ke 
    // baad bhi jab s1 me change hua toh vo reflect s2 me bhi hua, arrray ka reference copy hua hai */
    //}
    // Deep Copy Constructor
    Student(Student s1) {
        marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        for (int i = 0; i < marks.length; i++) {
            this.marks[i] = s1.marks[i];// copy array elements
        }
    }

    Student() {
        marks = new int[3];
        System.out.println("Constructor is called");
    }

    Student(String name) {
        marks = new int[3];
        this.name = name;
    }

    Student(int roll) {
        marks = new int[3];
        this.roll = roll;
    }

}
