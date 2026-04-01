public class ReverseLL{
static class ListNode {
int val;
ListNode next;
ListNode(int val) { 
this.val = val; 
this.next = null; 
}
}
public ListNode reverseList(ListNode head){
ListNode prev = null;
ListNode current = head;
while(current!=null){
ListNode next = current.next;
current.next = prev;
prev = current;
current = next;
}
return prev;
}
public static void main(String[] args) {
ListNode head = new ListNode(1);
head.next = new ListNode(2);
head.next.next = new ListNode(3);
ReverseLL obj = new ReverseLL();
ListNode reversed = obj.reverseList(head);
ListNode temp = reversed;
while (temp != null) {
System.out.print(temp.val + " ");
temp = temp.next;
}
System.out.println();
}
}
