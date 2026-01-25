import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        String exp = "(2 + {3 + [4 + 5]})";

        if (isBalanced(exp)) {
            System.out.println("Expression is valid.");
        } else {
            throw new RuntimeException("Error: Bracket missing or mismatched!");
        }
    }

    public static boolean isBalanced(String exp) {
        Stack<Character> stack = new Stack<>();

        for (char c : exp.toCharArray()) {

            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            }

            else if (c == ')' || c == '}' || c == ']') {

                if (stack.isEmpty()) return false;

                char top = stack.pop();

                if ((c == ')' && top != '(') ||
                        (c == '}' && top != '{') ||
                        (c == ']' && top != '[')) {
                    return false;
                }
            }
        }

        // If stack empty → all matched. If not → opening bracket missing
        return stack.isEmpty();
    }
}
