public class IntList {
    int size;
    Node head;

    public IntList() {
        size = 0;
        head = null;
    }

    // creates a list from the elements of an array
    public IntList(int[] array) {
        this();
        if (array == null) {
            throw new IllegalArgumentException("Input array must not be null");
        }
        addAll(array);
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addFirst(int x) {
        head = new Node(x, head);
        size++;
    }

    public void addLast(int x) {
        Node last = new Node(x, null);
        if (head == null) {
            head = last;
        } else {
            Node i = head;
            while (i.next != null) {
                i = i.next;
            }
            i.next = last;
        }
        size++;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder("head->");
        Node i = head;
        while (i != null) {
            s.append(i.x);
            s.append("->");
            i = i.next;
        }
        s.append("null");
        return s.toString();
    }

    private void checkIndex(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index " + i + " out of bounds for size " + size);
        }
    }

    private Node nodeAt(int i) {
        checkIndex(i);
        Node curr = head;
        for (int k = 0; k < i; k++) {
            curr = curr.next;
        }
        return curr;
    }

    public void add(int i, int x) {
        if (i < 0 || i > size) {
            throw new IndexOutOfBoundsException("Index " + i + " out of bounds for size " + size);
        }
        if (i == 0) {
            addFirst(x);
            return;
        }
        Node prev = head;
        for (int k = 0; k < i - 1; k++) {
            prev = prev.next;
        }
        prev.next = new Node(x, prev.next);
        size++;
    }

    public int removeFirst() {
        if (head == null) {
            throw new IllegalStateException("List is empty");
        }
        int removed = head.x;
        head = head.next;
        size--;
        return removed;
    }

    public int removeLast() {
        if (head == null) {
            throw new IllegalStateException("List is empty");
        }
        if (head.next == null) {
            int removed = head.x;
            head = null;
            size--;
            return removed;
        }
        Node prev = head;
        while (prev.next.next != null) {
            prev = prev.next;
        }
        int removed = prev.next.x;
        prev.next = null;
        size--;
        return removed;
    }

    public int remove(int i) {
        checkIndex(i);
        if (i == 0) {
            return removeFirst();
        }
        Node prev = head;
        for (int k = 0; k < i - 1; k++) {
            prev = prev.next;
        }
        Node target = prev.next;
        int removed = target.x;
        prev.next = target.next;
        size--;
        return removed;
    }

    public int get(int i) {
        return nodeAt(i).x;
    }

    public int set(int i, int x) {
        Node target = nodeAt(i);
        int oldValue = target.x;
        target.x = x;
        return oldValue;
    }

    // reverses the list in-place (re-arranges the links)
    public void reverse() {
        Node prev = null;
        Node curr = head;
        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    // removes all elements that are equal to x
    public void removeElements(int x) {
        while (head != null && head.x == x) {
            head = head.next;
            size--;
        }
        Node curr = head;
        while (curr != null && curr.next != null) {
            if (curr.next.x == x) {
                curr.next = curr.next.next;
                size--;
            } else {
                curr = curr.next;
            }
        }
    }

    // appends all elements from the array in the same order they appear in the array
    public void addAll(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Input array must not be null");
        }
        if (array.length == 0) {
            return;
        }
        Node tail = head;
        if (tail != null) {
            while (tail.next != null) {
                tail = tail.next;
            }
        }
        for (int value : array) {
            Node node = new Node(value, null);
            if (tail == null) {
                head = node;
                tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
            size++;
        }
    }

    // converts the list to an array of values
    public int[] toArray() {
        int[] result = new int[size];
        Node curr = head;
        int idx = 0;
        while (curr != null) {
            result[idx++] = curr.x;
            curr = curr.next;
        }
        return result;
    }

    class Node {
        int x;
        Node next;

        Node(int x, Node next) {
            this.x = x;
            this.next = next;
        }
    }

    public static void main(String[] args) {
        IntList list = new IntList();
        System.out.println(list);
        list.addFirst(5);
        list.addLast(7);
        list.addLast(3);
        System.out.println(list);
    }
}
