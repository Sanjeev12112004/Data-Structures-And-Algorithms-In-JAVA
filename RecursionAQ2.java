
public class RecursionAQ2 {

    public static void Change(String n, int i) {
        if (i == n.length() || n.charAt(n.length() - 1) == 0) {
            return;
        }

        if (n.charAt(i) == '0') {
            System.out.print("zero" + " ");
        }
        if (n.charAt(i) == '1') {
            System.out.print("one" + " ");
        }
        if (n.charAt(i) == '2') {
            System.out.print("two" + " ");
        }
        if (n.charAt(i) == '3') {
            System.out.print("three" + " ");
        }
        if (n.charAt(i) == '4') {
            System.out.print("four" + " ");
        }
        if (n.charAt(i) == '5') {
            System.out.print("five" + " ");
        }
        if (n.charAt(i) == '6') {
            System.out.print("six" + " ");
        }
        if (n.charAt(i) == '7') {
            System.out.print("seven" + " ");
        }
        if (n.charAt(i) == '8') {
            System.out.print("eight" + " ");
        }
        if (n.charAt(i) == '9') {
            System.out.print("nine" + " ");
        }
        Change(n, i + 1);
    }

    public static void main(String[] args) {
        Change("10", 0);
    }
}
