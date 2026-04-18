/* Inheritance Analysis */
public class OOPS6 {

    public static void main(String[] args) {
        Fish shark = new Fish();
        shark.eat(); // Output: Fish eats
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

class Fish extends Animal {// derived class,  using extends we can inherit properties of other class

    int fins;

    void swim() {
        System.out.println("swims");
    }
}
