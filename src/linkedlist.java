import java.util.LinkedList;
import java.util.List;

public class linkedlist {
    public static void main(String[] args) {
        List<Integer> L1=new LinkedList<>();
        L1.add(10);
        L1.add(20);
        L1.add(30);
        System.out.println(L1);
        L1.add(1,40);
        System.out.println(L1);
        L1.addFirst(50);
        System.out.println(L1);
        L1.addLast(60);
        System.out.println(L1);
        L1.remove(1);
        System.out.println(L1);
        L1.removeFirst();
        System.out.println(L1);
        System.out.println(L1.get(2));
        System.out.println(L1.size());
        System.out.println(L1.contains(40));
        System.out.println(L1.reversed());
        System.out.println(L1.removeLast());
        System.out.println(L1.set(1,20));
    }
}

