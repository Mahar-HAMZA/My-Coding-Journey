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

    public void removeElements(int val) {
        Node slow=null;
        Node fast=head;

        while(fast != null){
            if(fast == head && fast.data == val){
                head=fast.next;
                slow=head;
                fast=fast.next;
            }
            else if(fast.data == val){
                slow.next=fast.next;
                fast=fast.next;
            }
            else{
                slow=fast;
                fast=fast.next;
            }
        }
    }
}
public class Main {

    public static void main(String[] args) {

        List list = new List();

        list.createNode(1);
        list.createNode(2);
        list.createNode(2);
        list.createNode(2);
        list.createNode(3);

        int val = 2;

        System.out.println("Original List:");
        list.display();

        list.removeElements(val);

        System.out.println("Updated List:");
        list.display();
    }
}