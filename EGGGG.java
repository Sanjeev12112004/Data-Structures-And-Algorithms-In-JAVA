public class EGGGG{
    public static void main(String[] args) {
        int a=1;
        int b=2;
        System.out.println("Before swap: " + a + " " + b);
        a = (a + b) - (b = a);
        System.out.println(a + " " + b);
    }
}