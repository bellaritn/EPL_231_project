package alphabet;
public class Edge {
	public String label; // Η συμβολοσειρά της ακμής
	public CompressedTrieNode child; // Ο κόμβος παιδί
	public int importance;
	public boolean occupied;


//com
	public Edge(String label, CompressedTrieNode child) {
		this.label = (label == null) ? "" : label;
		this.child = child;
		importance =0;
		occupied=true;

	}
}



