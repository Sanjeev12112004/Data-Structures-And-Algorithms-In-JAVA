/* Activity selection Problem
 * 
 * if activities sorted on the basis of end time:
 */
// import java.util.*;

// public class Greedy01 {
//     public static void main(String[] args) {
//         int start[] = { 1, 3, 0, 5, 8, 5 };
//         int end[] = { 2, 4, 6, 7, 9, 9 };
//         int maxAct = 0;
//         ArrayList<Integer> ans = new ArrayList<>();
//         // activity 1 always selected
//         maxAct = 1;
//         ans.add(0);
//         int last_end = end[0];
//         for (int i = 1; i < end.length; i++) {
//             if (start[i] >= last_end) {
//                 maxAct++;
//                 ans.add(i);
//                 last_end = end[i];
//             }
//         }
//         for (int i = 0; i < ans.size(); i++) {
//             System.out.print("A" + ans.get(i) + " ");
//         }
//         System.out.println();
//         System.out.println("Maxm no. of activity will be:" + maxAct);
//     }
// }
// But what if not sorted on basis of end time and sorted activity on basis of start time
// then we create matrix method detatiled explanation in notes
import java.util.*;

public class Greedy01 {

    public static void main(String[] args) {
        int start[] = {1, 3, 0, 5, 8, 5};
        int end[] = {2, 4, 6, 7, 9, 9};
        ArrayList<Integer> ans = new ArrayList<>();
        int activities[][] = new int[start.length][3];
        for (int i = 0; i < start.length; i++) {
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }
        Arrays.sort(activities, Comparator.comparingDouble(o -> o[2]));// eska mtlb matrix activity ko sort kro basis of end time 
        // lambda function hai ek trike sa

        int maxAct = 0;
        // activity 1 always selected
        maxAct = 1;
        ans.add(activities[0][0]);
        int last_end = activities[0][2];
        for (int i = 1; i < end.length; i++) {
            if (activities[i][1] >= last_end) {
                maxAct++;
                ans.add(activities[i][0]);
                last_end = activities[i][2];
            }
        }
        for (int i = 0; i < ans.size(); i++) {
            System.out.print("A" + ans.get(i) + " ");
        }
        System.out.println();
        System.out.println("Maxm no. of activity will be:" + maxAct);
    }

}
