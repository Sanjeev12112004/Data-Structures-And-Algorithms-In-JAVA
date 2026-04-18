/* Constructors Analysis */

public class OOPS3 {

    public static void main(String[] args) {
        Student s1 = new Student("Pallavi");
        // System.out.println(s1.name);

    }
}

class Student {

    String name;
    int roll;

    Student(String name) {// constructor definition
        // this.name = name;// this keyword is used to refer to the current object
        System.out.println("Constructor is called");
    }
}
