public class IntDeque {
    private int size;
    private int[] array;
    private int front;
    private int rear;

    // no-argument constructor
    public IntDeque() {
        size = 0;
        array = new int[1];
        front = 0;
        rear = 0;
    }

    // custom constructor
    public IntDeque(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        size = 0;
        array = new int[capacity];
        front = 0;
        rear = 0;
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity <= array.length) {
            return;
        }
        int newCapacity = array.length;
        while (newCapacity < minCapacity) {
            newCapacity *= 2;
        }
        int[] next = new int[newCapacity];
        for (int i = 0; i < size; i++) {
            next[i] = array[(front + i) % array.length];
        }
        array = next;
        front = 0;
        rear = size;
    }

    // adds x at the beginning
    public void addFirst(int x) {
        ensureCapacity(size + 1);
        front = (front - 1 + array.length) % array.length;
        array[front] = x;
        size++;
    }

    // returns the first element
    public int peekFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        return array[front];
    }

    // removes and returns the first element
    public int removeFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        int value = array[front];
        front = (front + 1) % array.length;
        size--;
        return value;
    }

    // adds x at the end
    public void addLast(int x) {
        ensureCapacity(size + 1);
        array[rear] = x;
        rear = (rear + 1) % array.length;
        size++;
    }

    // returns the last element
    public int peekLast() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        int lastIndex = (rear - 1 + array.length) % array.length;
        return array[lastIndex];
    }

    // removes and returns the last element
    public int removeLast() {
        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }
        rear = (rear - 1 + array.length) % array.length;
        int value = array[rear];
        size--;
        return value;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int getSize() {
        return size;
    }

    // returns a copy of the deque as an array
    // so that the first element is at position 0
    // and the last element is at position size-1
    public int[] toArray() {
        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = array[(front + i) % array.length];
        }
        return result;
    }

    @Override
    public String toString() {
        // should print logical view of the deque from the first element to the last
        // e.g. [5, 3, 6, 7], 5 is the first element, and 7 is the last
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(array[(front + i) % array.length]);
        }
        sb.append("]");
        return sb.toString();
    }
}

   
