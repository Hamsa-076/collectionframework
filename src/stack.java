import java.util.Stack;

public class stack {
    public static void main(String[] args) {
        Stack<Integer> S = new Stack<>();

        S.push(10);
        S.push(20);
        S.push(30);
        S.add(40);

        System.out.println(S);

        S.pop();
        System.out.println(S);

        S.add(2, 70);
        System.out.println(S);

        System.out.println(S.search(20));
    }
}