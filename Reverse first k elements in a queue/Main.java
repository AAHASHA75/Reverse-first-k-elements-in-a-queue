import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Stack;

class Main {
    public static void main(String[] args) {
    Queue<Integer> que = new ArrayDeque<>();

    que.offer(10);
    que.offer(20);
    que.offer(30);
    que.offer(40);
    que.offer(50);
    que.offer(60);
    
    int k = 3;

    removeFirstKelement(que, k);

    System.out.println(que);
}
    public static void removeFirstKelement(Queue<Integer> que, int k) {
        Stack<Integer> stack = new Stack<>();

        for(int i =0; i < k; i++) {
            stack.push(que.remove());
        } 

        for(int i =0; i < k ; i++) {
            que.offer(stack.pop());
        }

        int remain = que.size() - k;

        for(int i =0; i < remain; i++) {
            que.offer(que.remove());
        }
    }
}
