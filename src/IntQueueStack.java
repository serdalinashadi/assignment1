public class IntQueueStack implements IntStack {
    private IntQueue q1, q2;

    public IntQueueStack() {
        q1 = new IntListQueue();
        q2 = new IntListQueue();
    }

    @Override
    public void push(int x) {
        q2.enqueue(x);
        while (!q1.empty()) {
            q2.enqueue(q1.dequeue());
        }
        IntQueue temp = q1;
        q1 = q2;
        q2 = temp;
    }

    @Override
    public int pop() {
        if (empty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return q1.dequeue();
    }

    @Override
    public int peek() {
        if (empty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return q1.peek();
    }

    @Override
    public boolean empty() {
        return q1.empty();
    }

    @Override
    public String toString() {
        return q1.toString();
    }

    static void main() {
        IntStack s = new IntQueueStack();
        System.out.println(s);
    }
}

 
