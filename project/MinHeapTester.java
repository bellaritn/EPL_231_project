import project.Edge;
import project.MinHeap;

public class MinHeapTester {
    public static void main(String[] args) {
        System.out.println("=== MINHEAP COMPREHENSIVE TESTER ===\n");
        
        // Test 1: Basic insertion and properties
        System.out.println("TEST 1: Basic Insertion and Properties");
        MinHeap heap1 = new MinHeap(5);
        
        // Test empty heap
        System.out.println("Empty heap - isEmpty: " + heap1.isEmpty());
        System.out.println("Empty heap - size: " + heap1.size());
        System.out.println("Empty heap - getMin: " + heap1.getMin());
        
        // Insert first element
        Edge edge1 = new Edge("test1", null);
        edge1.importance = 10;
        heap1.insert(edge1);
        
        System.out.println("After 1 insert - isEmpty: " + heap1.isEmpty());
        System.out.println("After 1 insert - size: " + heap1.size());
        System.out.println("After 1 insert - getMin importance: " + heap1.getMin().importance);
        
        // Insert second element (smaller - should become new min)
        Edge edge2 = new Edge("test2", null);
        edge2.importance = 5;
        heap1.insert(edge2);
        
        System.out.println("After 2 inserts - size: " + heap1.size());
        System.out.println("After 2 inserts - getMin importance: " + heap1.getMin().importance);
        
        // Test 2: Min-heap property maintenance
        System.out.println("\nTEST 2: Min-Heap Property Maintenance");
        MinHeap heap2 = new MinHeap(10);
        
        // Insert in random order
        Edge edge3 = new Edge("word1", null);
        edge3.importance = 25;
        heap2.insert(edge3);
        
        Edge edge4 = new Edge("word2", null);
        edge4.importance = 10;
        heap2.insert(edge4);
        
        Edge edge5 = new Edge("word3", null);
        edge5.importance = 40;
        heap2.insert(edge5);
        
        Edge edge6 = new Edge("word4", null);
        edge6.importance = 5;
        heap2.insert(edge6);
        
        Edge edge7 = new Edge("word5", null);
        edge7.importance = 30;
        heap2.insert(edge7);
        
        System.out.println("Heap size after 5 inserts: " + heap2.size());
        System.out.println("Current min importance: " + heap2.getMin().importance + " (expected: 5)");
        
        // Verify min-heap property by removing all elements
        System.out.println("Removing elements in order:");
        int prev = -1;
        while (!heap2.isEmpty()) {
            Edge min = heap2.removeMin();
            System.out.println("Removed: " + min.label + " with importance: " + min.importance);
            if (prev != -1 && min.importance < prev) {
                System.out.println("ERROR: Heap property violated! " + min.importance + " < " + prev);
            }
            prev = min.importance;
        }
        
        // Test 3: Remove min operations
        System.out.println("\nTEST 3: Remove Min Operations");
        MinHeap heap3 = new MinHeap(6);
        
        // Insert elements
        Edge edge8 = new Edge("A", null);
        edge8.importance = 15;
        heap3.insert(edge8);
        
        Edge edge9 = new Edge("B", null);
        edge9.importance = 3;
        heap3.insert(edge9);
        
        Edge edge10 = new Edge("C", null);
        edge10.importance = 8;
        heap3.insert(edge10);
        
        Edge edge11 = new Edge("D", null);
        edge11.importance = 20;
        heap3.insert(edge11);
        
        Edge edge12 = new Edge("E", null);
        edge12.importance = 1;
        heap3.insert(edge12);
        
        System.out.println("Initial min: " + heap3.getMin().importance + " (expected: 1)");
        
        // Remove min
        Edge min1 = heap3.removeMin();
        System.out.println("Removed min: " + min1.importance + " (expected: 1)");
        System.out.println("New min: " + heap3.getMin().importance + " (expected: 3)");
        System.out.println("Size after removal: " + heap3.size() + " (expected: 4)");
        
        // Remove another min
        Edge min2 = heap3.removeMin();
        System.out.println("Removed min: " + min2.importance + " (expected: 3)");
        System.out.println("New min: " + heap3.getMin().importance + " (expected: 8)");
        
        // Remove all elements
        System.out.println("Removing remaining elements:");
        while (!heap3.isEmpty()) {
            Edge min = heap3.removeMin();
            System.out.println("Removed: " + min.importance);
        }
        
        System.out.println("Heap empty after all removals: " + heap3.isEmpty());
        System.out.println("Remove from empty heap: " + heap3.removeMin());
        
        // Test 4: Edge cases
        System.out.println("\nTEST 4: Edge Cases");
        // Test single element
        MinHeap heap4 = new MinHeap(1);
        Edge edge13 = new Edge("single", null);
        edge13.importance = 100;
        heap4.insert(edge13);
        System.out.println("Single element - min: " + heap4.getMin().importance);
        System.out.println("Single element - remove: " + heap4.removeMin().importance);
        System.out.println("Single element - empty after remove: " + heap4.isEmpty());
        
        // Test duplicate importances
        MinHeap heap5 = new MinHeap(4);
        Edge edge14 = new Edge("dup1", null);
        edge14.importance = 10;
        heap5.insert(edge14);
        
        Edge edge15 = new Edge("dup2", null);
        edge15.importance = 10;
        heap5.insert(edge15);
        
        Edge edge16 = new Edge("dup3", null);
        edge16.importance = 10;
        heap5.insert(edge16);
        
        System.out.println("Duplicates - size: " + heap5.size());
        System.out.println("Duplicates - min: " + heap5.getMin().importance);
        
        // Remove one duplicate
        heap5.removeMin();
        System.out.println("After removing one duplicate - size: " + heap5.size());
        System.out.println("After removing one duplicate - min: " + heap5.getMin().importance);
        
        // Test 5: Full heap behavior
        System.out.println("\nTEST 5: Full Heap Behavior");
        MinHeap heap6 = new MinHeap(3);
        
        // Fill the heap
        Edge edge17 = new Edge("A", null);
        edge17.importance = 5;
        heap6.insert(edge17);
        
        Edge edge18 = new Edge("B", null);
        edge18.importance = 3;
        heap6.insert(edge18);
        
        Edge edge19 = new Edge("C", null);
        edge19.importance = 7;
        heap6.insert(edge19);
        
        System.out.println("Full heap - isFull: " + heap6.isFull());
        System.out.println("Full heap - size: " + heap6.size());
        
        // Try to insert into full heap
        try {
            Edge edge20 = new Edge("D", null);
            edge20.importance = 2;
            heap6.insert(edge20);
            System.out.println("ERROR: Should have thrown exception for full heap!");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Correctly caught exception for full heap: " + e.getMessage());
        }
        
        // Make space and insert again
        heap6.removeMin(); // Remove 3
        Edge edge21 = new Edge("E", null);
        edge21.importance = 1;
        heap6.insert(edge21); // Should work now
        
        System.out.println("After removal and new insert - size: " + heap6.size());
        System.out.println("After removal and new insert - min: " + heap6.getMin().importance);
        
        // Bonus test: Top-K scenario simulation
        System.out.println("\nBONUS TEST: Top-K Scenario Simulation");
        MinHeap heap7 = new MinHeap(3); // Heap for top-3
        
        // Simulate finding words with different frequencies
        System.out.println("Processing candidates for top-3:");
        
        Edge candidate1 = new Edge("apple", null);
        candidate1.importance = 50;
        if (!heap7.isFull()) {
            heap7.insert(candidate1);
            System.out.println("Inserted: " + candidate1.label + " (" + candidate1.importance + ")");
        }
        
        Edge candidate2 = new Edge("application", null);
        candidate2.importance = 30;
        if (!heap7.isFull()) {
            heap7.insert(candidate2);
            System.out.println("Inserted: " + candidate2.label + " (" + candidate2.importance + ")");
        }
        
        Edge candidate3 = new Edge("ape", null);
        candidate3.importance = 10;
        if (!heap7.isFull()) {
            heap7.insert(candidate3);
            System.out.println("Inserted: " + candidate3.label + " (" + candidate3.importance + ")");
        }
        
        Edge candidate4 = new Edge("apt", null);
        candidate4.importance = 5;
        if (heap7.isFull() && candidate4.importance > heap7.getMin().importance) {
            Edge oldMin = heap7.removeMin();
            heap7.insert(candidate4);
            System.out.println("Replaced: " + oldMin.label + " (" + oldMin.importance + 
                             ") with: " + candidate4.label + " (" + candidate4.importance + ")");
        } else {
            System.out.println("Skipped: " + candidate4.label + " (" + candidate4.importance + 
                             ") - not in top-3");
        }
        
        Edge candidate5 = new Edge("apricot", null);
        candidate5.importance = 25;
        if (heap7.isFull() && candidate5.importance > heap7.getMin().importance) {
            Edge oldMin = heap7.removeMin();
            heap7.insert(candidate5);
            System.out.println("Replaced: " + oldMin.label + " (" + oldMin.importance + 
                             ") with: " + candidate5.label + " (" + candidate5.importance + ")");
        } else {
            System.out.println("Skipped: " + candidate5.label + " (" + candidate5.importance + 
                             ") - not in top-3");
        }
        
        // Get final top-3
        System.out.println("\nFinal top-3 (in ascending order):");
        while (!heap7.isEmpty()) {
            Edge result = heap7.removeMin();
            System.out.println(result.label + " - " + result.importance);
        }
        
        System.out.println("\n=== ALL TESTS COMPLETED ===");
    }
}
