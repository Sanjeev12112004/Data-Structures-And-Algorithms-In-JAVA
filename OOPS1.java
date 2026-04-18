/* We are learnig about class and objects how to create and use and many more other concepts also. */

public class OOPS1 {

    public static void main(String[] args) {
        Pen p1 = new Pen();// ye ham object create kar rhe hain of Pen class aur Pen() ek consructor hai aage padhenga
        p1.setColor("Blue");
        System.out.println(p1.color);
        p1.setTip(10);
        System.out.println(p1.tip);
        p1.color = "Yellow";// ye ham object ke property ko change kar rhe hain
        System.out.println(p1.color);
        BankAccount BA = new BankAccount();
        BA.name = "asdf";
        // BA.password = "12345";// not possivble because of private access modifier.
        BA.setPassword("12345");
    }
}

class BankAccount {

    public String name;
    private String password;

    private void setPassword(String pwd) {
        password = pwd;
    }
}

class Pen {

    String color;
    int tip;

    void setColor(String newColor) {
        color = newColor;
    }

    void setTip(int newTip) {
        tip = newTip;
    }
}
