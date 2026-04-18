/* super keyword */

public class OOPS14 {

    public static void main(String[] args) {
        Horse h1 = new Horse();
        System.out.println(h1.color);

    }

}

class Animal {

    String color;

    Animal() {
        System.out.println("Animal constructor is called");
    }
}

class Horse extends Animal {

    Horse() {
        super.color = "brown";// calling Animal constructor , defalult bhi call hota hai vaise
        System.out.println("Horse Constructor is called");
    }
}
