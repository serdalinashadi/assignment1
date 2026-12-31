public class IntListQueue implements IntQueue {
    private IntList queue;

    IntListQueue() {
        queue = new IntList();
    }

    @Override
    public void enqueue(int x) {
        queue.addLast(x);
    }

    @Override
    public int dequeue() {
        if (empty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return queue.removeFirst();
    }

    @Override
    public int peek() {
        if (empty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return queue.get(0);
    }

    @Override
    public boolean empty() {
        return queue.isEmpty();
    }

    @Override
    public String toString() {
        return queue.toString();
    }

    static void main() {
        IntListQueue q = new IntListQueue();
        System.out.println(q);
    }
}
