package Stack;
import java.util.*;

public class DuplicateParenthesis {
    public static boolean isDuplicate(String str) {
        Stack<Character> s = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // Closing parenthesis
            if (ch == ')') {
                int count = 0;
                while (s.peek() != '(') { // Added () to peek
                    s.pop();
                    count++;
                }
                if (count < 1) {
                    return true; // Duplicate found
                } else {
                    s.pop(); // Pop the opening '('
                }
            } else {
                // Opening parenthesis, operators, and operands
                s.push(ch);
            }
        }

        return false; // Added missing return statement
    }

    public static void main(String[] args) {
        String str1 = "((a+b))"; // true
        String str2 = "(a-b)";   // false
        System.out.println(isDuplicate(str1));
        System.out.println(isDuplicate(str2));
    }
}
