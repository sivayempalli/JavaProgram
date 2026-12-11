package LeetCode_75;

public class Delete_the_Middle_Node_Linked_List {
    public static void main(String[] args) {

    }
}

class Delete_the_Middle_Node_Linked_List_Solution {

    public class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
    
    public ListNode deleteMiddle(ListNode head) {

        if(head == null || head.next == null){
            return  null;
        }

        ListNode prev = null;
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        prev.next = slow.next;
        return  head;
    }
}
