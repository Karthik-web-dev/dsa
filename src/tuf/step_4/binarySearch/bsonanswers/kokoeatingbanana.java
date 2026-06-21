package tuf.step_4.binarySearch.bsonanswers;

import java.io.*;
import java.util.*;

public class kokoeatingbanana {
    static final boolean LOCAL = true;

    private static int reqTime(ArrayList<Integer> arr, int hourly) {
        int totalhrs = 0;
        for (int i = 0; i < arr.size(); i++) {
            totalhrs += Math.ceil((double)arr.get(i)/(double)hourly);
        }
        return totalhrs;
    }

    private static int max_element(ArrayList<Integer> arr) {
        int max = 0;
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i) >= max) {
                max = arr.get(i);
            }
        }
        return max;
    }

    private static int kokobananas(ArrayList<Integer> arr, int h) {
        int low = 1;
        int high = max_element(arr);

        while(low <= high) {
            int mid = low + (high-low)/2;
            if (reqTime(arr, mid) <= h) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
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
        int h = sc.nextInt();
        int n = sc.nextInt();
        ArrayList<Integer> input = new ArrayList<>();
        
        for(int y = 0; y < n; y++) {
            if (sc.hasNextInt()) {
                input.add(sc.nextInt());
            }
        }
        
        System.out.println(kokobananas(input, h));
        
        sc.close();
    }
}
/* NOTE: Figuring out the range is very important on bsonanswers as the range will be determining the time complexity of the problem. 
 *
 * Koko eating bananas : Return the minimum integer k such that koko can eat all bananas within h hours 
 * For example consider : 3 6 7 11 and the speed (k) of eating bananas is 3 bananas/hour
 * So for finishing this pile, Koko will take 1 + 2 + 3 + 4 = 10 hours to eat all the bananas 
 * NOTE: We always take the ceil of the hours thingy, we cannot do it like eat 7 bananas in 2.something hours and carry forward. 
 *
 * Now if we take k as 4 bananas/hour then Koko will take 1 + 2 + 2 + 3 = 8 hours -> Exactly what was expected. Simialrly, if we take 5,6,7,8,.... Koko will still be taking <=8 hours. Now to find the maximum speed k for this problem. Let's say i take 13, it will still take 4 hours, 11 will also take 4 hours but when you take 10, it might take slightly more than 4... Noticed something? 
 * FIX: The maximum per hour (k) is the maximum number of bananas in a pile. 
 *
 * WARNING: That means the answers lies between [1....11] where 11 is the maximum number of bananas in a pile. Now let's observe the pattern
 * Here if we observe this :
 *                          1 2 3 4 5 6 7 8 9 10 11
 *                          x x x c c c c c c  c  c -> x is not possible, c is possible
 * See that there's a defined boundary which seperates the possible answers and other numbers. When there is surety of boundary then we can implement binary search. This is somewhat close to mid in binary search. Also if you see that the range(1,11) is a monotonically increasing set of values hence we can say it is "sorted" and hence binary search can be applied.
 *
 * x x x c c c c c c c c 
 * |                   |
 * low                high
 * Observe that low and high are on opposite polarity, low is on not possible and high is on possible
 *
 * x x x c c c c c c c c
 *     | | 
 *  high low
 * High ended up on not possible and low ended on possible, this is how you observe in bianry search.
 *
 * FIX: Time complexity: O(N) x log2(max(array))
 *
 * */
