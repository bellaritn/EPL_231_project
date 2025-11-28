package project;

/**
 * MinHeap class implementing a minimum heap data structure for Edge objects.
 * The heap is organized based on the importance value of the child nodes of the
 * edges.
 * 
 * @author Your Name
 * @version 1.0
 */
public class MinHeap {
    /**
     * Array to store the heap elements.
     */
    private Edge contents[];

    /**
     * Current size of the heap.
     */
    private int size;

    /**
     * Maximum capacity of the heap.
     */
    private int maxsize;

    /**
     * Constructor for MinHeap.
     * 
     * @param n Maximum capacity of the heap.
     */
    public MinHeap(int n) {
        this.contents = new Edge[n + 1]; // 1-based indexing
        this.size = 0;
        this.maxsize = n;
    }

    /**
     * Checks if the heap is empty.
     * 
     * @return True if the heap is empty, false otherwise.
     */
    public boolean isEmpty() {
        return this.size == 0;
    }

    /**
     * Checks if the heap is full.
     * 
     * @return True if the heap is full, false otherwise.
     */
    public boolean isFull() {
        return this.size == this.maxsize;
    }

    /**
     * Returns the current size of the heap.
     * 
     * @return The number of elements in the heap.
     */
    public int size() {
        return this.size;
    }

    /**
     * Returns the minimum element (root) of the heap without removing it.
     * 
     * @return
     */
    public Edge getMin() {
        if (isEmpty()) {
            return null;
        }
        return contents[1];
    }

    /**
     * Returns the importance of the child node of the given edge.
     * 
     * @param e The edge whose child's importance is to be retrieved.
     * @return The importance value of the child node of the edge.
     */
    private int importanceOf(Edge e) {
        if (e == null || e.child == null)
            return 0;
        return e.child.importance;
    }

    /**
     * Inserts an edge into the heap.
     * 
     * @param edge The edge to be inserted.
     * @throws ArrayIndexOutOfBoundsException if the heap is full.
     */
    public void insert(Edge edge) throws ArrayIndexOutOfBoundsException {
        if (edge == null)
            return;

        if (isFull()) {
            throw new ArrayIndexOutOfBoundsException("heap is full");
        }
        size++;
        contents[size] = edge;
        percolateUp(size);
    }

    /**
     * Percolates an element up the heap to maintain the heap property.
     * 
     * @param index The index of the element to be percolated up.
     */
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

    /**
     * Percolates an element down the heap to maintain the heap property.
     * 
     * @param index The index of the element to be percolated down.
     */
    private void percolateDown(int index) {
        int child = index * 2;
        Edge temp = contents[index];

        while (child <= size) {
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

    /**
     * Removes and returns the minimum element (root) of the heap.
     * 
     * @return The edge with the minimum importance value.
     */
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

    /**
     * Performs heap sort and returns a sorted array of edges based on the
     * importance of their child nodes.
     * 
     * @return An array of edges sorted by the importance of their child nodes.
     */
    public Edge[] heapSort() {
        Edge[] sorted = new Edge[size];
        MinHeap tempHeap = copy();

        for (int i = 0; i < sorted.length; i++) {
            sorted[i] = tempHeap.removeMin();
        }

        return sorted;
    }

    /**
     * Creates a copy of the current heap.
     * 
     * @return A new MinHeap object that is a copy of the current heap.
     */
    private MinHeap copy() {
        MinHeap copy = new MinHeap(this.maxsize);
        for (int i = 1; i <= this.size; i++) {
            copy.contents[i] = this.contents[i];
        }
        copy.size = this.size;
        return copy;
    }
}