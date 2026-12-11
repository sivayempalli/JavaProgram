package LeetCode_75;

public class Count_Good_Nodes_Binary_Tree {
    public static void main(String[] args) {

    }
}


class Solution {

    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }


    public int goodNodes(TreeNode root) {
        //curr root maxval till now ,count
        return findGoodNodes(root,Integer.MAX_VALUE);
    }

    public int findGoodNodes(TreeNode node, int maxVal){

        if(node == null){
            return 0;
        }

        int count = 0;

        if(node.val > maxVal){
            count++;
        }
        count += findGoodNodes(node.left, Math.max(maxVal, node.val));
        count += findGoodNodes(node.right , Math.max(maxVal, node.val));
        return count;

    }


}
