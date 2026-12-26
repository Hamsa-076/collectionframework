import java.util.HashSet;
import java.util.Set;

public class set {
    public static void main(String[] args) {
        Set<Integer> s1=new HashSet<>();
        s1.add(100);
        s1.add(20);
        s1.add(20);
        s1.add(30);
        s1.add(22);
        s1.add(21);
        s1.add(23);
        System.out.println(s1);
        System.out.println(s1.contains(3));
        System.out.println(s1.equals(2));
        System.out.println(s1.remove(4));
        System.out.println(s1.size());
        System.out.println(s1.add(2));
        System.out.println(s1);
    }
}
