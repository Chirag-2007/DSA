// 203. Remove Linked List Elements

import java.util.Scanner;

public class Question190 {

    public static ListNode removeElements(ListNode head, int val) {
        if(head == null) return null;
        head.next = removeElements(head.next, val);
        if(head.val == val){
            return head.next;
        }
        return head;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        for(int i = 0; i < n; i++){
            int value = sc.nextInt();
            temp.next = new ListNode(value);
            temp = temp.next;
        }

        int val = sc.nextInt();
        ListNode head = removeElements(dummy.next, val);
        temp = head;
        while(temp != null){
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
        sc.close();
    }
}
