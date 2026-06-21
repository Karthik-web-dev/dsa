package tuf.step_4.binarySearch.bsonanswers;

import java.io.*;
import java.util.*;

public class MinMaxDistToGasStations {
    static final boolean LOCAL = true;

    private static int minizeDistBwGasStations(ArrayList<Integer> stations, int k) {
        int low = ;
        int high = ;
        while (low <= high) {
            int mid = low + (high - low)/2;
        }
    }

    public static void main(String[] args) throws Exception {
        if (LOCAL) {
            System.setIn(new FileInputStream("input.txt"));
            System.setOut(new PrintStream("output.txt"));
        }
        Scanner sc = new Scanner(System.in);
        
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }
        int k = sc.nextInt();
        int n = sc.nextInt();
        ArrayList<Integer> input = new ArrayList<>();
        
        for(int y = 0; y < n; y++) {
            if (sc.hasNextInt()) {
                input.add(sc.nextInt());
            }
        }

        System.out.println(minizeDistBwGasStations(input, k));
        sc.close();
    }
}
/* Minimize the maximum distance between gas stations. 
 * arr[] = [ 1 2 3 4 5 ] -> Coordinates of gas stations. It's given that they are not necessarily consequetive but they're sorted.
 * Your task is to place k new gas stations and minimize the max dist between any two gas stations
 * [ 1 2 3 4 5 6 7 8 9 ] -> One way to place gas stations. The dist between any two consq gas stations has max dist of 1. Ans : 1
 * [ 1 1.25 1.5 1.75 2 3 4 4.5 5 ] -> decimals are allowed but you're not allowed to change the already existing gas stations. The max dist is 1 hence answer is 1.
 * [ 1 1.5 2 2.5 3 3.5 4 4.5 5] -> max dist is 0.5 which is to be minimized. THis is the minimum hence the answer to this problem is 0.5
 * FIX: Answers within 10^-6 of the actual answer will be accepted
 * 
 * Let's consider [1 13 17 23] and k = 5
 * Let's divide it into three sections like this : [ 1 _ 13 _ 17 _ 23 ]
 *                                                     |    |    |
 *                                          section    0    1    2
 * Since the section 0 is the widest with dist 12, we will place the first gas station between 1 and 13 at 7.  Let's represent the distances between them in an array to understand properly.
 * First the distances were like [ 12 4 6], Now it is [6 6 4 6], 6 being the maximum.
 * Let's place the second gas station between any of the 6s. Like: [1 7 13 17 20 23] and dists: [ 6 6 4 3 3 ].
 *
 * Now let's do the third gas station and place it somewhere in between 1 and 13 and do it like : 13 - 1/ 2 + 1 = 4... So it will now look likw :
 * [1 5 9 13 17 20 23] and [4 4 4 4 3 3]. 
 *
 * Let;s do the fourth gas station and place it between 13 and 17 this time,,, 17 - 13 / 1 + 1 = 2. So it looks like:
 * [1 5 9 13 15 17 20 23] and [4 4 4 2 2 3 3]
 *
 * Now the last gas station and let's palce it between 1 and 13 since it's segments has the largest max dist of 4 in between... it will look like :
 * 13 - 1 / 3 + 1 = 3 so : [1 4 7 10 13 15 17 20 23] and [3 3 3 3 2 2 3 3] -> hence making the answer 3.
 *
 * TODO: 
 * The formula to find the segment distances will be like : (End - Start)/(number of gas stations in between + 1). For example : We need to place one between 17 and 23. 
 * It will be like 23 - 17 / 1 + 1 = 3
 *
 *
 *
 * */
