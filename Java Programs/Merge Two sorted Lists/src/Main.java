class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {

    Node head;
    Node tail;

    public void insert(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    public void display(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
    
    public Node mergeTwoLists(Node list1, Node list2) {
        Node head1=null;
        Node tail1=null;
        Node temp1=null;
        int count=0;

        while(list1 != null && list2 != null){
            if(list1.data <= list2.data){
                temp1=list1.next;
                if(count == 0){
                    head1=list1;
                    tail1=list1;
                    count++;
                }
                else{
                    tail1.next=list1;
                    tail1=list1;
                }
                list1=temp1;
            }
            else{
                temp1=list2.next;
                if(count == 0){
                    head1=list2;
                    tail1=list2;
                    count++;
                }
                else{
                    tail1.next=list2;
                    tail1=list2;
                }
                list2=temp1;
            }
        }
        if(tail1 == null){
            return list1 != null ? list1 : list2;
        }
        if(list1 != null){
            tail1.next=list1;
        }
        else{
            tail1.next=list2;
        }

        return head1;
    }
}

public class Main {
    public static void main(String[] args) {

        LinkedList obj = new LinkedList();

        LinkedList list1 = new LinkedList();
        LinkedList list2 = new LinkedList();

        list1.insert(8);
        list1.insert(12);
        list1.insert(22);

        list2.insert(1);
        list2.insert(9);
        list2.insert(14);

        System.out.println("First List:");
        obj.display(list1.head);

        System.out.println("Second List:");
        obj.display(list2.head);

        Node mergedHead = obj.mergeTwoLists(list1.head, list2.head);

        System.out.println("Merged List:");
        obj.display(mergedHead);
    }
}