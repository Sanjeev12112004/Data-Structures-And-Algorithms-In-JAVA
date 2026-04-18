/* Types of Constructos */

public class OOPS4 {

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Shivani");
        Student s3 = new Student(45);
        System.out.println(s2.name);
        System.out.println(s3.age);
    }

}

class Student {

    String name;
    int age;

    Student() {// default constructor or non parameterized
        System.out.println("Contructor is called");

    }

    Student(String name) {
        /* niche ke dono parameterized aur example constructor overloading */
        this.name = name;
    }

    Student(int age) {
        this.age = age;
    }
}
