import java.util.PriorityQueue;

class MyPriorityQueue<E> extends PriorityQueue<E> implements Cloneable {
    @Override
    public MyPriorityQueue<E> clone() {
        MyPriorityQueue<E> clonedQueue = new MyPriorityQueue<>();
        clonedQueue.addAll(this);
        return clonedQueue;
    }
}
public class practical_24 {
    public static void main(String[] args) {
        MyPriorityQueue<Integer> originalQueue = new MyPriorityQueue<>();
        originalQueue.offer(10);
        originalQueue.offer(20);
        originalQueue.offer(30);

        MyPriorityQueue<Integer> clonedQueue = originalQueue.clone();

        originalQueue.offer(40);

        System.out.print("Original Queue: ");
        while (!originalQueue.isEmpty()) {
            System.out.print(originalQueue.poll() + " ");
        }

        System.out.println();

        System.out.print("Cloned Queue: ");
        while (!clonedQueue.isEmpty()) {
            System.out.print(clonedQueue.poll() + " ");
        }
    }
}
