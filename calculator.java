
import java.util.*;

public class calculator {

    public static void main(String[] args) {
        int n1, n2, result = 0;
        char ch;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers");
        n1 = sc.nextInt();
        n2 = sc.nextInt();
        System.out.println("Enter your operator");
        ch = sc.next().charAt(0);
        switch (ch) {
            case '+':
                result = (n1 + n2);
                break;
            case '-':
                result = (n1 - n2);
                break;
            case '*':
                result = (n1 * n2);
                break;
            case '%':
                result = (n1 % n2);
                break;
            case '/':
                result = (n1 % n2);
                break;
            default:
                System.out.println("Invalid Input");
        }
        System.out.println("Result = " + result);
    }

}
