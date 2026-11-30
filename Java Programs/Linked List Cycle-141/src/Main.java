public class Main {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node createList(int arr[], int pos) {
        if (arr.length == 0) {
            return null;
        }
        Node head = new Node(arr[0]);
        Node tail = head;

        Node cycleNode = null;

        if (pos == 0) {
            cycleNode = head;
        }

        for (int i = 1; i < arr.length; i++) {
            Node newNode = new Node(arr[i]);
            tail.next = newNode;
            tail = newNode;

            if (i == pos) {
                cycleNode = newNode;
            }
        }

        if (pos >= 0) {
            tail.next = cycleNode;
        }
        return head;
    }

    public static boolean hasCycle(Node head) {
        Node slow=head;
        Node fast=head;

        while(fast != null && fast.next != null){
            slow=slow.next;
            fast=fast.next.next;

            if(slow == fast){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int arr[] = {3, 2, 0, -4};
        int pos = 1;
        Node head = createList(arr, pos);
        System.out.println(hasCycle(head));
    }
}
