package LeetCode_75;

public class Find_Pivot_Index {
    public static void main(String[] args) {

    }
}

class Find_Pivot_Index_Solution {
    public int pivotIndex(int[] nums) {

        int totalSum = 0;
        for(int num : nums){
            totalSum += num;
        }

        int left = 0;
        int right = totalSum;

        for(int i=0; i<nums.length; i++){

            right -= nums[i];
            if(left == right){
                return  i;
            }
            left += nums[i];

        }

        return -1;

    }
}
