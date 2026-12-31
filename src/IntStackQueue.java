public class IntStackQueue implements IntQueue {
    private IntStack s1, s2;

    public IntStackQueue() {
        s1 = new IntArrayStack();
        s2 = new IntArrayStack();
    }

    private void shiftStacks() {
        if (s2.empty()) {
            while (!s1.empty()) {
                s2.push(s1.pop());
            }
        }
    }

    @Override
    public void enqueue(int x) {
        s1.push(x);
    }

    @Override
    public int dequeue() {
        if (empty()) {
            throw new IllegalStateException("Queue is empty");
        }
        shiftStacks();
        return s2.pop();
    }

    @Override
    public int peek() {
        if (empty()) {
            throw new IllegalStateException("Queue is empty");
        }
        shiftStacks();
        return s2.peek();
    }

    @Override
    public boolean empty() {
        return s1.empty() && s2.empty();
    }

    @Override
    public String toString() {
        return "in=" + s1.toString() + ", out=" + s2.toString();
    }

    static void main() {
        IntQueue q = new IntStackQueue();
        System.out.println(q);
    }
}

