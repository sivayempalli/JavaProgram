package LeetCode_75;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class Dota2_Senate {
    public static void main(String[] args) {

    }
}

class Dota2_Senate_Solution {
    public String predictPartyVictory(String senate) {

        Queue<Integer> radiant = new ArrayDeque<>();
        Queue<Integer> dire = new ArrayDeque<>();

        for (int i = 0; i < senate.length(); i++) {

            if (senate.charAt(i) == 'R') {
                radiant.offer(i);
            } else {
                dire.offer(i);
            }
        }

        int len = senate.length();

        while (!radiant.isEmpty() && !dire.isEmpty()) {

            int r =  radiant.poll();
            int d =  dire.poll();
            if (r < d) {
                radiant.offer(r + len);
            } else {
                dire.offer(d + len);
            }
        }

        if (!radiant.isEmpty()) {
            return "Radiant";
        }

        return "Dire";
    }
}
