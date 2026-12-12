// LL using Collection Framework
import java.util.*;

public class LL {
    public static void main(String args[]) {
        LinkedList<Integer> ll = new LinkedList<>();
        ll.addFirst(1);     // [1]
        ll.addLast(2);      // [1, 2]
        ll.add(1, 4);       // Inserts 4 at index 1 -> [1, 4, 2]
        System.out.println(ll);

        // remove
        ll.removeLast();    // Removes 2 -> [1, 4]
        ll.removeFirst();   // Removes 1 -> [4]
        System.out.println(ll);
    }
}
