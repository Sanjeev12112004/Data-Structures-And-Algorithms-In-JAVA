/* Method Overloading and method overriding */

public class OOPS10 {

    public static void main(String[] args) {
        // calc c = new calc();
        // System.out.println(c.sum(1, 2, 3));// method overloading
        // System.out.println((float) c.sum(12.5f, 3.5f));
        // System.out.println(c.sum(0, 8));

        Dog dg = new Dog();
        dg.eat();
    }
}

// class calc {
//     int sum(int a, int b, int c) {
//         return a + b + c;
//     }
//     int sum(int a, int b) {
//         return a + b;
//     }
//     float sum(float a, float b) {
//         return a + b;
//     }
// }
/* Method Overriding */
class Animal {

    void eat() {
        System.out.println("Eating...");
    }
}

class Dog extends Animal {

    void eat() {
        System.out.println("Dog is eating");
    }
}
