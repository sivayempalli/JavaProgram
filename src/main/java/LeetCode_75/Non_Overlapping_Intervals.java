package LeetCode_75;

import java.util.Arrays;

public class Non_Overlapping_Intervals {
    public static void main(String[] args) {

    }
}


class Non_Overlapping_Intervals_Solution {

//    public class Pair {
//        int x,y;
//        Pair(int x , int y){
//            this.x = x;
//            this.y = y;
//        }
//    }

    public int eraseOverlapIntervals(int[][] intervals) {
//        Arrays.sort(intervals,(a,b) ->  a[0] - b[0] );
//        return  solve(intervals,0,null);
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[1],b[1]));

        int minDeletion = 0;
        int start = Integer.MIN_VALUE;

        for(int[] interval : intervals){

            if(start <= interval[0]){
                start = interval[1];
            }
            else{
                minDeletion++;
            }

        }

        return  minDeletion;


    }
//    int solve(int[][] intervals, int curr , Pair pair){
//
//        //base case
//        if(intervals.length == curr){
//            return  0;
//        }
//
//        //pick
//
//        int minDeletion = Integer.MAX_VALUE;
//
//        if(pair == null || pair.y <= intervals[curr][0]){
//            minDeletion = Math.min( minDeletion, solve(intervals,curr+1,new Pair(intervals[curr][0],intervals[curr][1]) ));
//        }
//
//        return Math.min(minDeletion,1 + solve(intervals,curr+1, pair) );
//
//    }

}
