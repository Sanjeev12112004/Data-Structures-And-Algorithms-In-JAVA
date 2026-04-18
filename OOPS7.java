/* Multilevel inheritence */

public class OOPS7 {

    public static void main(String[] args) {
        Dog dobby = new Dog();// Creating an object of Dog class
        dobby.eat();
        //dobby.legs = 4;
        System.out.println(dobby.legs);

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

    int legs = 8;

}

class Dog extends Mammals {

    String breed;
}
