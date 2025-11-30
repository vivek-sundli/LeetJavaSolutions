public class Main{

    public static ListNode deleteNthFromLast(ListNode head,int n){
        ListNode fast = head;
        ListNode slow = head;

        for(int i=0 ; i<n ; i++){
            if(fast == null) return head;
            fast = fast.next;
        }
        if (fast == null) {
            return head.next;
        }
        while(fast.next != null){
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
        return head;
    }
    public static void displayList(ListNode head){
        while (head != null){
            System.out.print(head.val+" -> ");
            head = head.next;
        }
        System.out.printf("null");
    }
    public static void main(String[] args){
        ListNode n1 = new ListNode(1);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(3);
        ListNode n4 = new ListNode(4);
        ListNode n5 = new ListNode(5);
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n1 = deleteNthFromLast(n1,2);
        displayList(n1);
    }
}