import java.util.*; 
public class BasicSum {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n1, n2;
        System.out.println("Enter any two number to calc their sum:");
        n1 = sc.nextInt();
        n2 = sc.nextInt();
        int sum = n1 + n2;
        System.out.println("Sum is " + sum);
        sc.close();
    }
    
}
