package project;

public class MinHeap {
    private Edge contents[];
    private int size;
    private int maxsize;

    public MinHeap(int n) {
        this.contents = new Edge[n + 1];  // 1-based indexing
        this.size = 0;
        this.maxsize = n;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public boolean isFull() {
        return this.size == this.maxsize;
    }

    public int size() {
        return this.size;
    }

    public Edge getMin() {
        if (isEmpty()) {
            return null;
        }
        return contents[1];
    }

    // Βοηθητικό: ποια είναι η "σημαντικότητα" ενός edge;
    // Χρησιμοποιούμε το importance του παιδιού node.
    private int importanceOf(Edge e) {
        if (e == null || e.child == null) return 0;
        return e.child.importance;
    }

    public void insert(Edge edge) throws ArrayIndexOutOfBoundsException {
        if (edge == null) return;

        if (isFull()) {
            throw new ArrayIndexOutOfBoundsException("heap is full");
        }
        size++;
        contents[size] = edge;
        percolateUp(size);
    }

    private void percolateUp(int index) {
        int parent = index / 2;
        Edge temp = contents[index];

        while (parent > 0 &&
               importanceOf(contents[parent]) > importanceOf(temp)) {

            contents[index] = contents[parent];
            index = parent;
            parent = parent / 2;
        }

        contents[index] = temp;
    }

    private void percolateDown(int index) {
        int child = index * 2;
        Edge temp = contents[index];

        while (child <= size) {
            // βρες το παιδί με τη μικρότερη importance
            if (child < size &&
                importanceOf(contents[child + 1]) < importanceOf(contents[child])) {
                child++;
            }

            if (importanceOf(temp) > importanceOf(contents[child])) {
                contents[index] = contents[child];
                index = child;
                child = child * 2;
            } else {
                break;
            }
        }
        contents[index] = temp;
    }

    public Edge removeMin() {
        if (isEmpty()) {
            return null;
        }

        Edge min = contents[1];
        contents[1] = contents[size];
        size--;
        if (!isEmpty()) {
            percolateDown(1);
        }
        return min;
    }

    // επιστρέφει τα στοιχεία σε αύξουσα σειρά importance
    public Edge[] heapSort() {
        Edge[] sorted = new Edge[size];
        MinHeap tempHeap = copy();

        for (int i = 0; i < sorted.length; i++) {
            sorted[i] = tempHeap.removeMin();
        }
        return sorted;
    }

    private MinHeap copy() {
        MinHeap copy = new MinHeap(this.maxsize);
        for (int i = 1; i <= this.size; i++) {
            copy.contents[i] = this.contents[i];
        }
        copy.size = this.size;
        return copy;
    }
}