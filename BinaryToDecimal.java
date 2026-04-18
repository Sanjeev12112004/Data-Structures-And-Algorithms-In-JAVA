
public class BinaryToDecimal {

    public static void BinToDec(int binNum) {
        int p = 0, sum = 0;
        int myNum = binNum;
        while (binNum > 0) {
            int last = binNum % 10;
            sum += (last * (int) Math.pow(2, p));
            p++;
            binNum = binNum / 10;
        }
        System.out.println("Decimal of" + myNum + "is" + sum);
    }

    public static void main(String[] args) {
        BinToDec(111);
    }
}
