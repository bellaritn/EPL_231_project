package testers;

import project.CompressedTrie;
import project.CompressedTrieNode;
import project.Edge;
import project.MinHeap;

public class MinHeapTester {
    public static void main(String[] args) {

        CompressedTrie trie = new CompressedTrie();

        System.out.println("=== INSERT WORDS ===");
        trie.insert("apple");
        trie.insert("app");
        trie.insert("apply");
        trie.insert("banana");
        trie.insert("band");
        trie.insert("bandit");
        trie.insert("cat");
        trie.insert("car");
        trie.insert("carbon");

        System.out.println("Inserted words.");

        // === Increasing importance ===
        System.out.println("\n=== ADD IMPORTANCE ===");
        trie.addimportance("apple");
        trie.addimportance("apple");
        trie.addimportance("app");
        trie.addimportance("band");
        trie.addimportance("band");
        trie.addimportance("band");
        trie.addimportance("carbon");

        System.out.println("Importance values increased.");

        // Let's manually test search
        System.out.println("\n=== SEARCH TESTS ===");
        System.out.println("search('apple'): " + trie.searchTrie("apple"));
        System.out.println("search('apply'): " + trie.searchTrie("apply"));
        System.out.println("search('band'): " + trie.searchTrie("band"));
        System.out.println("search('banana'): " + trie.searchTrie("banana"));
        System.out.println("search('dog'): " + trie.searchTrie("dog"));

        // Now create a MinHeap to test sorting by importance
        System.out.println("\n=== HEAP TEST ===");
        MinHeap heap = new MinHeap(10);

        // We simulate “edges” for nodes by using dummy edges
        // IMPORTANT: importance exists in the node, NOT in the edge.
        Edge e1 = new Edge("apple", null);
        e1.child = new CompressedTrieNode();
        e1.child.importance = getImportanceOf(trie, "apple");

        Edge e2 = new Edge("app", null);
        e2.child = new CompressedTrieNode();
        e2.child.importance = getImportanceOf(trie, "app");

        Edge e3 = new Edge("band", null);
        e3.child = new CompressedTrieNode();
        e3.child.importance = getImportanceOf(trie, "band");

        Edge e4 = new Edge("carbon", null);
        e4.child = new CompressedTrieNode();
        e4.child.importance = getImportanceOf(trie, "carbon");

        Edge e5 = new Edge("cat", null);
        e5.child = new CompressedTrieNode();
        e5.child.importance = getImportanceOf(trie, "cat");

        try {
            heap.insert(e1);
            heap.insert(e2);
            heap.insert(e3);
            heap.insert(e4);
            heap.insert(e5);
        } catch (Exception ex) {
            System.out.println("Heap insertion error: " + ex.getMessage());
        }

        System.out.println("=== HEAP SORT (ascending importance) ===");
        Edge[] sorted = heap.heapSort();
        for (Edge e : sorted) {
            if (e != null && e.child != null)
                System.out.println(e.label + " -> importance " + e.child.importance);
        }

        System.out.println("\n=== TEST COMPLETE ===");
    }

    // Helper to extract importance from the CompressedTrie
    private static int getImportanceOf(CompressedTrie trie, String word) {
        return getImportanceHelper(trie.root, word);
    }

    private static int getImportanceHelper(CompressedTrieNode node, String word) {
        if (word.isEmpty()) {
            return node.importance;
        }

        Edge edge = node.getEdgeByFirstChar(word.charAt(0));
        if (edge == null) return 0;

        String label = edge.label;

        if (word.startsWith(label)) {
            return getImportanceHelper(edge.child, word.substring(label.length()));
        }

        return 0;
    }
}
