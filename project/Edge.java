package project;

public class Edge {
	public String label; // Η συμβολοσειρά της ακμής
	public CompressedTrieNode child; // Ο κόμβος παιδί
	public boolean occupied;

	// com
	public Edge(String label, CompressedTrieNode child) {
		this.label = (label == null) ? "" : label;
		this.child = child;
		occupied = true;

	}

	public String toString() {
		if (child != null) {
			return label + " : " + child.importance;
		} else {
			return label + " : 0";
		}
	}
}
