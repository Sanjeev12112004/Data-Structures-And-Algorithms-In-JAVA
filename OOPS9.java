/* Hybrid Inheritance */

public class OOPS9 {

    public static void main(String[] args) {
        Human h1 = new Human();
        h1.breathe();
        h1.eat();

    }

}

class Animal {

    void eat() {
        System.out.println("Eating...");
    }

    void breathe() {
        System.out.println("Breathe");
    }
}

class Fish extends Animal {

    void swim() {
        System.out.println("Swimming...");
    }
}

class Bird extends Animal {

    void fly() {
        System.out.println("Flying...");
    }
}

class Mammal extends Animal {

    void walk() {
        System.out.println("Walking...");
    }
}

class Shark extends Fish {

    void attack() {
        System.out.println("Attacking...");
    }
}

class Peacock extends Bird {

    void dance() {
        System.out.println("Dancing...");
    }
}

class Lion extends Mammal {

    void roar() {
        System.out.println("Roaring...");
    }
}

class Human extends Mammal {

    void speak() {
        System.out.println("Speaking...");
    }
}
