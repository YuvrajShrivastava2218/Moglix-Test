
import java.util.*;

public class Main {

    public static int findLongestValid(String str) {

        Stack<Integer> stack = new Stack<>();
        stack.push(-1);

        int longestLength = 0;

        for (int index = 0; index < str.length(); index++) {

            char bracket = str.charAt(index);

            if (bracket == '(') {
                stack.push(index);
            } 
            else {
                stack.pop();

                if (stack.isEmpty()) {
                    stack.push(index);
                } 
                else {
                    int currentLength = index - stack.peek();

                    longestLength = Math.max(longestLength, currentLength);
                }
            }
        }

        return longestLength;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String parentheses = input.nextLine();

        int answer = findLongestValid(parentheses);

        System.out.println(answer);

        input.close();
    }
}
