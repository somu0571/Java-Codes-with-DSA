package Queue;
import java.util.*;
public class Deques {
    public static void main(String args[]) {
        Deque<Integer> d = new LinkedList<>();
        d.addFirst(1);
        d.addFirst(1);
        System.out.println(d);
        d.removeFirst();
        System.out.println(d);
        System.out.println("first el = " + d.getFirst());
        System.out.println("last el = " + d.getLast());
    }
}
