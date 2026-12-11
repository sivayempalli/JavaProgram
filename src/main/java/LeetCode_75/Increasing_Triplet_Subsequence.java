package LeetCode_75;

public class Increasing_Triplet_Subsequence {
    public static void main(String[] args) {

    }
}

class Increasing_Triplet_Subsequence_Solution {
    public boolean increasingTriplet(int[] nums) {

        int first = nums[0];
        int second = first;
        boolean secondFound = false;

        for(int i=1; i<nums.length; i++){

            if(nums[i] > first){

                if(!secondFound){
                    second = nums[i];
                    secondFound = true;
                }else if(nums[i] > second){
                    return  true;
                }
                else{
                    second = nums[i];
                }

            }else{
                first = nums[i];
            }

        }

        return false;
    }
}
