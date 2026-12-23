package Queue;
import java.util.*;

public class StackfromDeques {
    static class Stack {
        Deque<Integer> d = new LinkedList<>();

        public boolean isEmpty() {
            return d.isEmpty();
        }

        public void push(int data) {
            d.addLast(data);
        }

        public int pop() {
            if (isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }
            return d.removeLast();
        }

        public int peek() {
            if (isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }
            return d.getLast();
        }
    }

    public static void main(String args[]) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);

        System.out.println("Top element (peek): " + s.peek());
        while (!s.isEmpty()) {
            System.out.println(s.pop());
        }
    }
}

