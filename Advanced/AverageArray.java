
import java.util.*;

public class AverageArray {

    public static void main(String[] args) {
        int n, sum = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of subjects: ");
        n = sc.nextInt();
        int marks[] = new int[n];
        for (int i = 0; i < n; i++) {
            marks[i] = sc.nextInt();// loop sa b onput ho skta hai
        }
        for (int j = 0; j < n; j++) {
            sum = sum + marks[j];
        }
        System.out.println("Sum of marks is :" + ((sum)));
        sc.close();
    }

}
