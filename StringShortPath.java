/* Calculating shortest path for given directions from origin */


 /* Here Time complexity is linear i.e., T.C= O(n)*/
public class StringShortPath {

    public static float CalcShortPath(String str) {
        int n = str.length();
        int x = 0, y = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'N') {
                y++;
            } else if (str.charAt(i) == 'S') {
                y--;
            } else if (str.charAt(i) == 'E') {
                x++;
            } else if (str.charAt(i) == 'W') {
                x--;
            }
        }
        return (float) Math.sqrt((x * x) + (y * y));// sqrt(x^2 + y^2) origin sa hai so no need to write zero
    }

    public static void main(String[] args) {
        String str = "WWWNNNSSSEEE";
        System.out.println("Shortest path is " + CalcShortPath(str));
    }
}
