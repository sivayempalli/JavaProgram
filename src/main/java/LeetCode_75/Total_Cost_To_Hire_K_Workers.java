package LeetCode_75;

import java.util.PriorityQueue;

public class Total_Cost_To_Hire_K_Workers {
    public static void main(String[] args) {

    }
}

class Total_Cost_To_Hire_K_Workers_Solution {
    public long totalCost(int[] costs, int k, int candidates) {

        PriorityQueue<Integer> fistHalf = new PriorityQueue<>();
        PriorityQueue<Integer> secondHalf = new PriorityQueue<>();

        int i=0;
        int j= costs.length-1;

        while(i < costs.length && i < candidates){
            fistHalf.add(costs[i]);
            i++;
        }

        while(j >= i && ( (costs.length-1-j) < candidates ) ){
            secondHalf.add(costs[j]);
            j--;
        }

        int totalCost = 0;


        while(k > 0){

            if(!fistHalf.isEmpty() && !secondHalf.isEmpty()){

                if(fistHalf.peek() <= secondHalf.peek()){
                    totalCost += fistHalf.poll();
                    if(i < j){
                        fistHalf.add(costs[i]);
                        i++;
                    }
                }else{
                    totalCost += secondHalf.poll();
                    if(i <= j){
                        secondHalf.add(costs[j]);
                        j--;
                    }
                }
            }else if(!fistHalf.isEmpty()){
                totalCost += fistHalf.poll();
                if(i <= j){
                    fistHalf.add(costs[i]);
                    i++;
                }
            }else{
                totalCost += secondHalf.poll();
                if(i <= j){
                    secondHalf.add(costs[j]);
                    j--;
                }
            }

            k--;
        }

        return totalCost;

    }
}
