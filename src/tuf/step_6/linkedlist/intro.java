package tuf.step_6.linkedlist;

import java.io.*;
import java.util.*;

public class intro {
    static final boolean LOCAL = true;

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
        int n = sc.nextInt();
        ArrayList<Integer> input = new ArrayList<>();
        
        for(int y = 0; y < n; y++) {
            if (sc.hasNextInt()) {
                input.add(sc.nextInt());
            }
        }

        

        for(int z = 0; z < input.size(); z++) {
            System.out.println(input.get(z));
        }
        
        sc.close();
    }
}


