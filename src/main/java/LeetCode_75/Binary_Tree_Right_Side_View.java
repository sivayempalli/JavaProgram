package LeetCode_75;

import java.util.*;

public class Binary_Tree_Right_Side_View {
    public static void main(String[] args) {

    }
}

class Binary_Tree_Right_Side_View_Solution {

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
    
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();

        Queue<TreeNode> queue = new LinkedList<>();

        queue.add(root);
        while(!queue.isEmpty()){
            int len = queue.size();
            int currLen = 0;

            while(currLen < len){

                TreeNode currNode = queue.poll();
                System.out.println(currNode.val);
                if(currLen == 0){
                    result.add(currNode.val);
                }

                if(currNode.right != null){
                    queue.add(currNode.right);
                }

                if(currNode.left != null){
                    queue.add(currNode.left);
                }

                currLen++;
            }

        }


        return  result;

    }
}