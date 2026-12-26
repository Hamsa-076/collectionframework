import java.util.PriorityQueue;
import java.util.Queue;

public class queue {
    public static void main(String[] args) {
        Queue<Integer> q1=new PriorityQueue<>();
        q1.offer(20);
        q1.offer(10);
        q1.offer(40);
        q1.offer(60);
        System.out.println(q1);
        System.out.println(q1.peek());
        System.out.println(q1);
        System.out.println(q1.poll());
        System.out.println(q1);
        System.out.println(q1.add(50));
        System.out.println(q1);
        System.out.println(q1.add(80));
        System.out.println(q1);
        System.out.println(q1.contains(3));
        System.out.println(q1);
        System.out.println(q1.element());
        System.out.println(q1);
        System.out.println(q1.equals(4));
        System.out.println(q1);


    }
}
