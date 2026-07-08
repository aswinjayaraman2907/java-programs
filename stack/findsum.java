import java.util.Stack;
public class findsum {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(60);
        stack.push(25);
        stack.push(80);
        stack.push(40);
        
        int sum = 0;
        while (!stack.isEmpty()) {
            sum += stack.pop();
        }
        System.out.println("Sum of elements: " + sum);

        }
    }