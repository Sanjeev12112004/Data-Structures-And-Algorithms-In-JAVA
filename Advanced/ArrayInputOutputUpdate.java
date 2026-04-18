
import java.util.*;

public class ArrayInputOutputUpdate {

    public static void main(String[] args) {
        int marks[] = new int[50];
        Scanner sc = new Scanner(System.in);
        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[2] = sc.nextInt();
        System.out.println("Physics :" + marks[0]);
        System.out.println("Chemistry: " + marks[1]);
        System.out.println("Maths: " + marks[2]);
        marks[0] = marks[1] + marks[2];// array operation also can be done
        System.out.println(marks[0]);
        int p = ((marks[0] + marks[1] + marks[2]) / 3);
        System.out.println("Percentage: " + p);
        System.err.println("Length of array: " + marks.length);// length of array can be determined by length function

    }
}
