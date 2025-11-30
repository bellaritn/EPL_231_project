/**
 * Package contains the implementation of the
 * compressed trie, classic trie, Robin Hood hashing, and the
 * text parsing and menu logic for the project.
 */
package ID1369644.ID1377659;

/**
 * CompressedTrieNode class representing a node in the compressed trie.
 * Each node contains a hash table of edges, a flag indicating if it marks the
 * end of a word,
 * and an importance value.
 * 
 * @author Iliada Koumna
 * @author Isabella Maria Nicolaou *
 *  @version 1.0
 */

public class CompressedTrieNode {
    /**
     * Hash table of edges for this node.
     */
    private RobinHoodHashing edgeTable;

    /**
     * Indicates whether this node marks the end of a word.
     */
    public boolean isEndOfWord;

    /**
     * Importance value of this node.
     */
    public int importance;

    /**
     * Constructor for CompressedTrieNode.
     */
    public CompressedTrieNode() {
        edgeTable = new RobinHoodHashing();
        isEndOfWord = false;
        importance = 0;
    }

    /**
     * Inserts an edge into the node's edge table.
     * 
     * @param edge The edge to be inserted.
     */
    public void insertEdge(Edge edge) {
        edgeTable.insert(edge);
    }

    /**
     * Retrieves an edge from the node's edge table based on the first character.
     * 
     * @param c The first character of the edge to be retrieved.
     * @return The edge corresponding to the given character, or null if not found.
     */
    public Edge getEdgeByFirstChar(char c) {
        return edgeTable.getEdge(c);
    }

    /**
     * Returns all outgoing edges stored at this node.
     *
     * @return an array containing all occupied edges; never {@code null}
     */
    public Edge[] getAllEdges() {
        return edgeTable.getAllEdges();
    }

}
