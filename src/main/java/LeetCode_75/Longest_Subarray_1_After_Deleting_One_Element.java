package LeetCode_75;

public class Longest_Subarray_1_After_Deleting_One_Element {
    public static void main(String[] args) {

    }
}

class Longest_Subarray_1_After_Deleting_One_Element_2Solution {
    public int longestSubarray(int[] nums) {

        int left = 0;
        int lastZeroIndex = -1;
        int maxLen = 0;

        for (int right = 0; right < nums.length; right++) {

            if (nums[right] == 0) {
                left = lastZeroIndex + 1;
                lastZeroIndex = right;
            }

            maxLen = Math.max(maxLen, right - left);
        }

        return maxLen;

//        int left = 0;
//        int right = 0;
//        boolean zeroFound = false;
//        int maxLen = 0;
//
//        while(right < nums.length){
//
//            if(zeroFound && nums[right] == 0){
//
//                while(left <= right){
//                    if(nums[left] == 0){
//                        zeroFound = false;
//                        left++;
//                        break;
//                    }else{
//                        left++;
//                    }
//                }
//
//            }
//            else{
//
//                int len ;
//                if(nums[right] == 0){
//                    zeroFound = true;
//                    len = right-left;
//                }else{
//                    len = right-left+1;
//                }
//                maxLen = Math.max(len,maxLen);
//
//                right++;
//            }
//
//        }
//
//        return  maxLen;


    }
}
