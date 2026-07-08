import java.util.LinkedList;
import java.util.Queue;
public class queue{
    public static void main(String[] args) {
        Queue<Integer> a = new LinkedList<>();

        a.offer(10);
        a.offer(20);
        a.offer(30);
        a.offer(40);
        a.offer(50);
        a.offer(60);


        System.out.println("Queue: " + a);

        System.out.println("Queue after peek " + a.peek());

        System.out.println("Stack after pop: " + a.poll());


        System.out.println("Is stack empty? " + a.isEmpty());

        System.out.println("Stack size: " + a.size());
    }
 
}