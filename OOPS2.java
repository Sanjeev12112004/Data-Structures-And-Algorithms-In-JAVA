/* getters and setters */

public class OOPS2 {

    /* We are learnig about class and objects how to create and use and many more other concepts also. */

    public static void main(String[] args) {
        Pen p1 = new Pen();// ye ham object create kar rhe hain of Pen class aur Pen() ek consructor hai aage padhenga
        p1.setColor("Blue");
        System.out.println(p1.getColor());
        p1.setTip(10);
        System.out.println(p1.getTip());
        p1.setColor("Yellow");// ye ham object ke property ko change kar rhe hain
        System.out.println(p1.getColor());

    }

}

class Pen {

    private String color;
    private int tip;

    String getColor() {// getters
        return this.color;
    }

    int getTip() {
        return this.tip;
    }

    void setColor(String newColor) {//setters
        this.color = newColor;
    }

    void setTip(int tip) {
        this.tip = tip;
    }
}
