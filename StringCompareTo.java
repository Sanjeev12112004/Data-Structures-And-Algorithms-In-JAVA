
public class StringCompareTo {

    public static void main(String[] args) {
        String fruits[] = {"apple", "mango", "banana"};
        String largest = fruits[0];
        for (int i = 1; i < fruits.length; i++) {
            if (largest.compareTo(fruits[i]) < 0) {
                largest = fruits[i];
            }
        }
        System.out.println(largest);
    }
}
/*yha pe lexicographically order me check kar rha using compareTo functon  upper and lower are equal*/
/*comparetoIgnoreCase  A is not equal to a */