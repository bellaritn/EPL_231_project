package project;

public class MinHeap {
    private Edge contents[];
    private int size;
    private int maxsize;

    public MinHeap(int n) {
        this.contents = new Edge[n + 1];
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

    public void insert(Edge edge) throws ArrayIndexOutOfBoundsException {
        if (isFull()) {
            throw new ArrayIndexOutOfBoundsException("heap is full");
        } else {
            size++;
            contents[size] = edge;
            PercolateUp(size);
        }
    }

    public void PercolateUp(int index) {

        int parent = index / 2;
        Edge temp = contents[index];

        while (parent > 0 && this.contents[parent].importance > temp.importance) {
            this.contents[index] = this.contents[parent];
            index = parent;
            parent = parent / 2;
        }

        this.contents[index] = temp;

    }

    public void PercolateDown(int index) {
        int child = index * 2;
        Edge temp = contents[index];

        while (child <= size) {
            if (child < size && contents[child + 1].importance < contents[child].importance)
                child++;
            if (temp.importance > contents[child].importance) {
                contents[index] = contents[child];
                index = child;
                child = child * 2;
            } else
                break;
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
        PercolateDown(1);
        return min;
    }

    //ascending order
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