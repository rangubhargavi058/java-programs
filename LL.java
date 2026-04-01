import java.util.Scanner;
class Node {
int data;
Node next;
Node(int data, Node next) {
this.data = data;
this.next = next;
}
}
class LL {
public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
LL l1 = new LL();
Node head = null;
int ch = 0;
int data = 0;
System.out.println("LinkedList Implementation");
the_loop:while (ch != 6) {
System.out.println("\n1.create 2.insert 3.deleteLast 4.search 5.display 6.exit");
ch = scan.nextInt();
switch (ch) {
case 1:
System.out.println("Enter a value");
data = scan.nextInt();
head = l1.createLL(data);
break;
case 2:
System.out.println("Enter a value");
data = scan.nextInt();
head = l1.insert(head, data);
break;
case 3:
head = l1.deleteLast(head);
break;
case 4:
System.out.println("Enter a value");
data = scan.nextInt();
l1.search(head, data);
break;
case 5:
l1.display(head);
break;
case 6:
break the_loop;
default:
System.out.println("Invalid choice");
}
}
scan.close();
}
Node createLL(int data) {
return new Node(data, null);
}
void display(Node head) {
if (head == null) {
System.out.println("List is empty");
return;
}
while (head != null) {
if (head.next == null) {
System.out.println(head.data);
} else {
System.out.print(head.data + "-->");
}
head = head.next;
}
}
Node insert(Node head, int data) {
Node temp = new Node(data, null);
if (head == null) {
return temp;
}
Node current = head;
while (current.next != null) {
current = current.next;
}
current.next = temp;
return head;
}
Node deleteLast(Node head) {
if (head == null) {
System.out.println("List is empty");
return null;
}
if (head.next == null) {
return null;
}
Node temp = head;
while (temp.next.next != null) {
temp = temp.next;
}
temp.next = null;
return head;
}
void search(Node head, int data) {
Node temp = head;
while (temp != null) {
if (temp.data == data) {
System.out.println("Value found: " + temp.data);
return;
}
temp = temp.next;
}
System.out.println("Value not found");
}
}