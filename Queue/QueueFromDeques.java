package Queue;

import java.util.*;

public class QueueFromDeques {
    static class Queue {
        Deque<Integer> d = new LinkedList<>();

        public boolean isEmpty() {
            return d.isEmpty();
        }

        public void add(int data) {
            d.addLast(data);
        }

        public int remove() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            return d.removeFirst();
        }

        public int peek() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            return d.getFirst();
        }
    }

    public static void main(String args[]) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);

        System.out.println("Front element (peek): " + q.peek());

        while (!q.isEmpty()) {
            System.out.println(q.remove());
        }
    }
}

