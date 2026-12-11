package LeetCode_75;

public class Longest_ZigZag_Path_Binary_Tree {
    public static void main(String[] args) {

    }
}

class Longest_ZigZag_Path_Binary_Tree_Solution {

    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    Integer maxLen = Integer.MIN_VALUE;
    public int longestZigZag(TreeNode root) {

        solve(root, false);
        return  maxLen;
    }

    int solve(TreeNode root, boolean leftRoot){

        if(root == null){
            return  0;
        }


        int leftLen = 0;
        int rightLen = 0;

        if(root.left != null){
            leftLen = 1 + solve(root.left,true);
        }

        if(root.right != null){
            rightLen =  1 + solve(root.right,false);
        }
        maxLen = Math.max(maxLen , Math.max(leftLen,rightLen));

        if(leftRoot){
            return  rightLen;
        }

        return leftLen;

    }
}
