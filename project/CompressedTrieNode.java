package project;
public class CompressedTrieNode {
    public RobinHoodHashing edgeTable; 
    public boolean isEndOfWord; 
    public int importance;

    public CompressedTrieNode() {
        edgeTable = new RobinHoodHashing();
        isEndOfWord = false;
        importance=0;
    }

    public void insertEdge(Edge edge) {
        edgeTable.insert(edge);
    }

    public Edge getEdgeByFirstChar(char c) {
        return edgeTable.getEdge(c);
    }


}
