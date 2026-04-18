
public class Testabc {

    public static void main(String[] args) {
        int n = 5;
        int m = 6; //kitna terms print hogaa

        int start = 1;
        int last = n;

        for (int i = 1; i <= m; i++) {
            if (i % 2 != 0) {
                System.out.print(start + " ");
                start++;
            } else {
                System.out.print(last + " ");
                last--;
            }
        }
    }
}
