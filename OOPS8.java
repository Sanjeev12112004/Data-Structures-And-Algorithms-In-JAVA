/* Hierarachial Inheritance */


 /* Multilevel inheritence */
public class OOPS8 {

    public static void main(String[] args) {
        Bird b1 = new Bird();
        b1.breathe();

    }
}

class Animal {// base class

    String color;

    void eat() {
        System.out.println("eats");
    }

    void breathe() {
        System.out.println("breathe");
    }
}

class Mammals extends Animal {

    void walk() {
        System.out.println("walks");
    }

}

class Fish extends Animal {

    void swim() {
        System.out.println("swims");
    }
}

class Bird extends Animal {

    void fly() {
        System.out.println("flies");
    }
}
