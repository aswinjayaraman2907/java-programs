import java.util.Stack;
public class stk{
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        stack.push(60);


        System.out.println("Stack: " + stack);

        System.out.println("Stack after peek " + stack.peek());

        System.out.println("Stack after pop: " + stack.pop());
        System.out.println("Stack after pop: " + stack.pop());
        System.out.println("Stack after pop: " + stack.pop());
        System.out.println("Stack after pop: " + stack.pop());
        System.out.println("Stack after pop: " + stack.pop());
        System.out.println("Stack after pop: " + stack.pop());


        System.out.println("Is stack empty? " + stack.isEmpty());

        System.out.println("Stack size: " + stack.size());
    }

}