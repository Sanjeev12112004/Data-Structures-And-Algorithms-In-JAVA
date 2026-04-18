
import java.util.*;

public class IncomeTaxCalc {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float income, tax;
        System.out.println("Enter your income: ");
        income = sc.nextFloat();
        if (income < 500000) {
            tax = 0;
        } else if (income >= 500000 && income < 1000000) {
            tax = income * 0.2f;
        } else {
            tax = (income * 0.3f);
        }
        System.out.println("Tax= " + tax);
        sc.close();

    }

}// ye electric bill jaisa concept nhi hai normal calc kr rhe tax payment
