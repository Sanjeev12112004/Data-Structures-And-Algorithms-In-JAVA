
import java.util.*;

class VotingTest {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age;
        System.out.println("Enter your Age: ");
        age = sc.nextInt();
        if (age >= 13 && age <= 18) {
            System.out.println("U Can Vote"); 
        }else {
            System.out.println("U Cannot vote");
        }
        sc.close();
    }
}
