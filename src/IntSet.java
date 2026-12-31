public class IntSet {
    private int size;
    private int[] array;

    public IntSet() {
        size = 0;
        array = new int[1];
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private int binarySearch(int x) {
        int left = 0;
        int right = size - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (array[mid] == x) {
                return mid;
            }
            if (array[mid] < x) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    private int lowerBound(int x) {
        int left = 0;
        int right = size;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (array[mid] < x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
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
            next[i] = array[i];
        }
        array = next;
    }

    // add x to the set
    public void add(int x) {
        int pos = lowerBound(x);
        if (pos < size && array[pos] == x) {
            return;
        }
        ensureCapacity(size + 1);
        for (int i = size; i > pos; i--) {
            array[i] = array[i - 1];
        }
        array[pos] = x;
        size++;
    }

    // removes x from the set
    public void remove(int x) {
        int index = binarySearch(x);
        if (index == -1) {
            return;
        }
        for (int i = index; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        size--;
    }

    // returns true if x belongs to the set
    // returns false otherwise
    public boolean contains(int x) {
        return binarySearch(x) != -1;
    }

    // returns true if this set is a subset of that set
    public boolean isSubsetOf(IntSet that) {
        if (that == null) {
            throw new IllegalArgumentException("Input IntSet must not be null");
        }
        if (this.size > that.size) {
            return false;
        }
        int i = 0;
        int j = 0;
        while (i < this.size && j < that.size) {
            if (this.array[i] == that.array[j]) {
                i++;
                j++;
            } else if (this.array[i] > that.array[j]) {
                j++;
            } else {
                return false;
            }
        }
        return i == this.size;
    }

    // return the mathematical union of this set with that set
    public IntSet union(IntSet that) {
        if (that == null) {
            throw new IllegalArgumentException("Input IntSet must not be null");
        }
        IntSet result = new IntSet();
        int i = 0;
        int j = 0;
        while (i < this.size && j < that.size) {
            if (this.array[i] < that.array[j]) {
                result.addLastUnchecked(this.array[i++]);
            } else if (this.array[i] > that.array[j]) {
                result.addLastUnchecked(that.array[j++]);
            } else {
                result.addLastUnchecked(this.array[i++]);
                j++;
            }
        }
        while (i < this.size) {
            result.addLastUnchecked(this.array[i++]);
        }
        while (j < that.size) {
            result.addLastUnchecked(that.array[j++]);
        }
        return result;
    }

    // return the mathematical intersection of this set with that set
    public IntSet intersection(IntSet that) {
        if (that == null) {
            throw new IllegalArgumentException("Input IntSet must not be null");
        }
        IntSet result = new IntSet();
        int i = 0;
        int j = 0;
        while (i < this.size && j < that.size) {
            if (this.array[i] < that.array[j]) {
                i++;
            } else if (this.array[i] > that.array[j]) {
                j++;
            } else {
                result.addLastUnchecked(this.array[i]);
                i++;
                j++;
            }
        }
        return result;
    }

    // return the difference of this and that sets
    // this - that
    public IntSet difference(IntSet that) {
        if (that == null) {
            throw new IllegalArgumentException("Input IntSet must not be null");
        }
        IntSet result = new IntSet();
        int i = 0;
        int j = 0;
        while (i < this.size && j < that.size) {
            if (this.array[i] < that.array[j]) {
                result.addLastUnchecked(this.array[i++]);
            } else if (this.array[i] > that.array[j]) {
                j++;
            } else {
                i++;
                j++;
            }
        }
        while (i < this.size) {
            result.addLastUnchecked(this.array[i++]);
        }
        return result;
    }

    // return the symmetric difference of this and that sets
    // (this - that) U (that - this)
    public IntSet symmetricDifference(IntSet that) {
        if (that == null) {
            throw new IllegalArgumentException("Input IntSet must not be null");
        }
        IntSet result = new IntSet();
        int i = 0;
        int j = 0;
        while (i < this.size && j < that.size) {
            if (this.array[i] < that.array[j]) {
                result.addLastUnchecked(this.array[i++]);
            } else if (this.array[i] > that.array[j]) {
                result.addLastUnchecked(that.array[j++]);
            } else {
                i++;
                j++;
            }
        }
        while (i < this.size) {
            result.addLastUnchecked(this.array[i++]);
        }
        while (j < that.size) {
            result.addLastUnchecked(that.array[j++]);
        }
        return result;
    }

    private void addLastUnchecked(int x) {
        ensureCapacity(size + 1);
        array[size++] = x;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("{");
        for (int i = 0; i < size - 1; i++) {
            s.append(array[i]).append(", ");
        }
        if (size > 0) {
            s.append(array[size - 1]);
        }
        s.append("}");
        return s.toString();
    }

    // returns the minimum element of the set
    public int min() {
        if (size == 0) {
            throw new IllegalStateException("Set is empty");
        }
        return array[0];
    }

    // returns the maximum element of the set
    public int max() {
        if (size == 0) {
            throw new IllegalStateException("Set is empty");
        }
        return array[size - 1];
    }

    // returns the set as an int[] array
    public int[] toArray() {
        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = array[i];
        }
        return result;
    }

    public static void main(String[] args) {
        IntSet a = new IntSet();
        a.add(5);
        a.add(1);
        a.add(3);
        a.add(3);
        IntSet b = new IntSet();
        b.add(3);
        b.add(4);
        b.add(5);
        System.out.println("A = " + a);
        System.out.println("B = " + b);
        System.out.println("union = " + a.union(b));
        System.out.println("intersection = " + a.intersection(b));
        System.out.println("difference = " + a.difference(b));
        System.out.println("symDiff = " + a.symmetricDifference(b));
    }
}
