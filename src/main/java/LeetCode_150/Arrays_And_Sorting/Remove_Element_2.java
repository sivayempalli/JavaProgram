package LeetCode_150.Arrays_And_Sorting;

public class Remove_Element_2 {
    public static void main(String[] args) {

        Remove_Element_2_Solution s = new Remove_Element_2_Solution();
        int[] nums1 = new int[]{0,1,2,2,3,0,4,2};
        int val = 2;
        int k = s.removeElement(nums1, val);

        for (int i = 0; i < k; i++) {
            System.out.print(nums1[i] + " ");
        }
    }
}

class Remove_Element_2_Solution {
    public int removeElement(int[] nums, int val) {

        /* int startIndex = 0;

        for (int currentIndex = 0; currentIndex < nums.length; currentIndex++) {
            if (nums[currentIndex] != val) {
                nums[startIndex] = nums[currentIndex];
                startIndex++;
            }
        }

        return startIndex;*/

        int n = nums.length;
        int startIndex = 0;
        int currentIndex = 0;

        while(startIndex < n ){
            if(nums[startIndex] != val){
                startIndex++;
                currentIndex++;
            }else{
                while(currentIndex < n){
                    if(nums[currentIndex] == val ){
                        currentIndex++;
                    }else{
                        break;
                    }
                }
                if(currentIndex == n){
                    break;
                }
                else{
                    int x = nums[startIndex];
                    nums[startIndex] = nums[currentIndex];
                    nums[currentIndex] = x;
                    currentIndex++;
                    startIndex++;
                }
            }

        }
        System.out.println(startIndex);
        return startIndex;

    }
}