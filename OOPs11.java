/* abstarct classs  */
 /* abstaract classes vo classes hoti hain jinke andar ham object nahi bana sakte hain. */
public class OOPs11 {

    public static void main(String[] args) {
        Horse h = new Horse();
        h.eat();
        h.walk();
        // Chicken ch = new Chicken();
        // ch.eat();
        // ch.walk();
        System.out.println(h.color);
    }
}

abstract class Animal {

     String color;

    Animal() {
        color = "Brown";// default color
    }

    void eat() {// non absract function
        System.out.println("Eating...");
    }

    abstract void walk();//abstract function
}

class Horse extends Animal {


    void changeColor() {
        color = "Yellow";
    }

    void walk() {
        System.out.println("Walks on 4 legs");
    }

}

class Chicken extends Animal {

    void changeColor() {
        color = "Brown";
    }

    void walk() {

        System.out.println("Walks on two legs");
    }
}
