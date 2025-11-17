package project;

public class CompressedTrieNode {
	private SinglyLinkedList edgeList; // λίστα από ακμές/παιδιά
	public boolean isEndOfWord; // true αν εδώ τελειώνει λέξη

	public CompressedTrieNode() {
		edgeList = new SinglyLinkedList();
		isEndOfWord = false;
	}

	public void insertEdge(Edge edge) {
		edgeList.insert(edge);
	}

	public Edge getEdgeByFirstChar(char c) {
		return edgeList.getEdge(c);
	}
}
