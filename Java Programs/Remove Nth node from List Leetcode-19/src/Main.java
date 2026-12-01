class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
class List {

    Node head;

    public void createNode(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    public void display() {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public void removeNthFromEnd(int n) {
        Node dummy=new Node(0);
        dummy.next=head;

        Node slow=dummy;
        Node fast=dummy;

        for(int i=0; i <= n; i++){
            fast=fast.next;
        }

        while(fast != null){
            fast=fast.next;
            slow=slow.next;
        }

        slow.next=slow.next.next;

        head=dummy.next;

    }
}
public class Main{

    public static void main(String[] args) {

        List list = new List();

        list.createNode(10);
        list.createNode(20);
        list.createNode(30);
        list.createNode(40);
        list.createNode(50);

        System.out.println("Original List:");
        list.display();

        list.removeNthFromEnd(2);

        System.out.println("Updated List:");
        list.display();
    }
}