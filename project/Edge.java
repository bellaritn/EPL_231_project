/**
 * Package contains the implementation of the
 * compressed trie, classic trie, Robin Hood hashing, and the
 * text parsing and menu logic for the project.
 */
package ID1369644.ID1377659;

/**
 * Edge class representing an edge in the compressed trie.
 * Each edge has a label and points to a child CompressedTrieNode.
 * 
 * @author Iliada Koumna
 * @author Isabella Maria Nicolaou *
 *  @version 1.0
 */
public class Edge {
	/**
	 * Label of the edge.
	 */
	public String label;

	/**
	 * Child node that this edge points to.
	 */
	public CompressedTrieNode child;

	/**
	 * Indicates whether this edge is occupied.
	 */
	public boolean occupied;

	/**
	 * Constructor for Edge.
	 * 
	 * @param label the label of the edge
	 * @param child the child CompressedTrieNode this edge points to
	 */
	public Edge(String label, CompressedTrieNode child) {
		this.label = (label == null) ? "" : label;
		this.child = child;
		occupied = true;

	}

	/**
	 * Returns a string representation of the edge.
	 * 
	 * @return a string in the format "label : importance"
	 */
	public String toString() {
		if (child != null) {
			return label + " : " + child.importance;
		} else {
			return label + " : 0";
		}
	}
}
