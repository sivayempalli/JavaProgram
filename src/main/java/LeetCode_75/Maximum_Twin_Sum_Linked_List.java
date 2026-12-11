package LeetCode_75;

import java.util.Stack;

public class Maximum_Twin_Sum_Linked_List {
    public static void main(String[] args) {

    }
}


/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Maximum_Twin_Sum_Linked_List_Solution {

      public class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
    public int pairSum(ListNode head) {

          int len  = 0;
          //Stack<Integer> st = new Stack<>();

          ListNode temp = head;
          while (temp != null){
              len++;
              temp = temp.next;
          }

          int mid = len/2;
          int[] arr = new int[mid];
          int maxPair = Integer.MIN_VALUE;

          temp = head;
          int indx = 0;
          while(temp != null){

              if(indx  < mid){
                  arr[indx] = temp.val;
              }else{
                  maxPair = Math.max(maxPair , arr[len-indx-1] + temp.val);
              }
              indx++;
              temp = temp.next;
          }
          return  maxPair;
    }
}
