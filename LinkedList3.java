class Node{
int data;
Node next;
Node(int data,Node next){
this.data = data;
this.next = next;
}
}
class LinkedList3{
public static void main(String[] args){
LinkedList3 l1 = new LinkedList3();
Node head;
head = l1.createll();
}
Node createll(){
Node n1 = new Node(500,null);
return n1;
}
}