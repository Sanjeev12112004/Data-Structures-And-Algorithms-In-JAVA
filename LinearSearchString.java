// Linear search

public class LinearSearchString {

    public static int Search(String strr[], int key) {
        for (int i = 0; i < strr.length; i++) {
            if (strr[i] == strr[key]) {
                return i;
            }

        }
        return -1;
    }

    public static void main(String[] args) {
        String strr[] = {"Sanjeev", "Shivani", "None", "other"};
        int key = 1;
        int index = Search(strr, key);
        if (index == -1) {
            System.out.println("Not Found");
        } else {
            System.out.println("Found at" + index);
        }
    }

}
