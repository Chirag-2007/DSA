// 2487. Remove Nodes From Linked List

class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next;}
}

public class Question191 {

    public static ListNode removeNodes(ListNode head) {
        if(head == null) return null;
        head.next = removeNodes(head.next);
        if(head.next != null && head.val < head.next.val){
            return head.next;
        }
        return head;
    }
    public static void main(String[] args) {
        ListNode head = new ListNode(5,
                new ListNode(2,
                new ListNode(13,
                new ListNode(3,
                new ListNode(8)))));

        head = removeNodes(head);

        while(head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
    }
}
