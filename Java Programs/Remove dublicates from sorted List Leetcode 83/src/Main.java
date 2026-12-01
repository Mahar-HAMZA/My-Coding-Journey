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

    public void deleteDuplicates() {
        Node slow=head;
        Node fast=null;
        if(head != null){
            fast=head.next;
        }

        while(fast != null){
            if(slow.data == fast.data){
                slow.next=fast.next;
                fast=fast.next;
            }
            else{
                slow=slow.next;
                fast=fast.next;
            }
        }
    }
}
public class Main {

    public static void main(String[] args) {

        List list = new List();

        list.createNode(1);
        list.createNode(1);
        list.createNode(2);
        list.createNode(3);
        list.createNode(3);

        System.out.println("Original List:");
        list.display();

        list.deleteDuplicates();

        System.out.println("Updated List:");
        list.display();
    }
}