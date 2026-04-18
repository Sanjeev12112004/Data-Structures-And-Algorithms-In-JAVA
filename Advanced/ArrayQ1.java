
import java.util.Scanner;

public class ArrayQ1 {

    public static void Calc(int marks[]) {
        int total = 0;
        float avg;
        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }
        avg = total / (float) marks.length;
        System.out.println("Total marks: " + total);
        System.out.println("Average :" + avg);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks[] = new int[5];
        System.out.println("Enter the marks of five subjects:");
        for (int i = 0; i < marks.length; i++) {
            marks[i] = sc.nextInt();
        }
        Calc(marks);
        sc.close();
    }
}
