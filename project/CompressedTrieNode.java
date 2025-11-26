package alphabet;
public class CompressedTrieNode {
    private RobinHoodHashing edgeTable; 
    public boolean isEndOfWord; 

    public CompressedTrieNode() {
        edgeTable = new RobinHoodHashing();
        isEndOfWord = false;
    }

    public void insertEdge(Edge edge) {
        edgeTable.insert(edge);
    }

    public Edge getEdgeByFirstChar(char c) {
        return edgeTable.getEdge(c);
    }
}
