
public class DecimalToBinary {

    public static void DecToBin(int num) {
        int p = 0;
        int binNum = 0;
        while (num > 0) {
            int rem = num % 2;//(divide by 2 kaa remainder)
            binNum += rem * (int) (Math.pow(10, p));
            p++;
            num = num / 2;

        }
        System.out.println("Binary Representation : " + binNum);
    }

    public static void main(String[] args) {
        DecToBin(15);
    }

}
