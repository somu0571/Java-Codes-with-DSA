public class LinkedList {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Creating head & tail
    public static Node head;
    public static Node tail;
    public static int size; // size calculating variable

    // Add First
    public void addFirst(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    // Add Last
    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    // Print LL
    public void printLL() {
        if (head == null) {
            System.out.println("LL is empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Add Middle
    public void addMiddle(int idx, int data) {
        if (idx == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        for (int i = 0; i < idx - 1; i++) {
            temp = temp.next;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // Remove First
    public int removeFirst() {
        if (head == null) {
            return -1;
        }
        int data = head.data;
        head = head.next;
        size--;
        return data;
    }

    // Remove Last
    public int removeLast() {
        if (size == 0) {
            return -1;
        }
        if (size == 1) {
            int data = head.data;
            head = tail = null;
            size--;
            return data;
        }
        Node prev = head;
        for (int i = 0; i < size - 2; i++) {
            prev = prev.next;
        }
        int data = tail.data;
        tail = prev;
        tail.next = null;
        size--;
        return data;
    }

    public int itrSearch(int key) { // iterative search
        Node temp = head;
        int i = 0;
        while (temp != null) {
            if (temp.data == key) {
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }

    public int helper(Node head, int key) { // recursive helper
        if (head == null) {
            return -1;
        }
        if (head.data == key) {
            return 0;
        }
        return helper(head.next, key);
    }

    public int recSearch(int key) { // recursive search
        return helper(head, key);
    }

    public void reverse() {
        Node prev = null;
        Node curr = tail = head;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    public void deleteNthfromEnd(int n) {
        // calculate size
        int sz = 0;
        Node temp = head;
        while(temp != null) {
            temp = temp.next;
            sz++;
        }

        if(n == sz) {
            head = head.next;
            return;
        }

        // sz-n
        int i = 1;
        int iToFind = sz-n;
        Node prev = head;
        while(i < iTofind) {
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        return;
    }

    public static void main(String args[]) {
        LinkedList ll = new LinkedList();
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addMiddle(1, 0);
        ll.addLast(5);
        ll.addLast(7);
        ll.printLL();
        System.out.println(ll.removeFirst());
        ll.printLL();
        System.out.println(size);
        System.out.println(ll.removeLast());
        ll.printLL();
        System.out.println(size);
        System.out.println(ll.itrSearch(2));
        System.out.println(ll.itrSearch(9));
        System.out.println(ll.recSearch(2));
        System.out.println(ll.recSearch(9));
        ll.reverse();
        ll.printLL();
        ll.deleteNthfromEnd(3);
    }
}
