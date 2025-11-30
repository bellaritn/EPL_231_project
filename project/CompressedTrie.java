/**
 * Package contains the implementation of the
 * compressed trie, classic trie, Robin Hood hashing, and the
 * text parsing and menu logic for the project.
 */
package ID1369644.ID1377659;


/**
 * Compressed Trie data structure implementation.
 * Handles insertion, searching, importance tracking,
 * and various prefix-based operations.
 * 
 * @author Iliada Koumna
 * @author Isabella Maria Nicolaou *
 *  @version 1.0
 */

public class CompressedTrie {
	/**
	 * Root node of the Compressed Trie.
	 */
	CompressedTrieNode root;

	/**
	 * Constructor to initialize the Compressed Trie.
	 */
	public CompressedTrie() {
		root = new CompressedTrieNode();
	}

	/**
	 * Inserts a word into the Compressed Trie recursively.
	 * 
	 * @param word The word to be inserted.
	 */
	public void insert(String word) {
		insertHelper(word, root);
	}

	/**
	 * Helper method for inserting a word into the Compressed Trie.
	 * 
	 * @param word The word to be inserted.
	 * @param node The current node in the Trie.
	 */
	private void insertHelper(String word, CompressedTrieNode node) {
		// if word is empty
		if (word.isEmpty()) {
			node.isEndOfWord = true;
			return;
		}

		Edge edge = node.getEdgeByFirstChar(word.charAt(0));

		// case 4
		if (edge == null) {
			CompressedTrieNode child = new CompressedTrieNode();
			child.isEndOfWord = true;
			node.insertEdge(new Edge(word, child));
			return;
		}

		String label = edge.label;

		// case 2 label einai prothema

		if (word.startsWith(label)) {
			String rest = word.substring(label.length());
			insertHelper(rest, edge.child);
			return;
		}

		// case 1 word einai label
		if (label.startsWith(word)) {

			String newlabel = label.substring(word.length());
			CompressedTrieNode oldChild = edge.child;

			CompressedTrieNode mid = new CompressedTrieNode();
			mid.isEndOfWord = true;

			mid.insertEdge(new Edge(newlabel, oldChild));

			edge.label = word;
			edge.child = mid;
			return;
		}

		// case 3 common prefix
		int min = Math.min(word.length(), label.length());
		int i = 0;
		while (i < min && word.charAt(i) == label.charAt(i)) {
			i++;
		}

		if (i > 0) {
			String common = label.substring(0, i);
			String newlabel = label.substring(i);
			String newword = word.substring(i);

			CompressedTrieNode oldChild = edge.child;

			CompressedTrieNode mid = new CompressedTrieNode();
			mid.isEndOfWord = false;

			mid.insertEdge(new Edge(newlabel, oldChild));

			CompressedTrieNode newChild = new CompressedTrieNode();
			newChild.isEndOfWord = true;
			mid.insertEdge(new Edge(newword, newChild));

			edge.label = common;
			edge.child = mid;
			return;
		}

		CompressedTrieNode newChild = new CompressedTrieNode();
		newChild.isEndOfWord = true;
		node.insertEdge(new Edge(word, newChild));
	}

	/**
	 * Searches for a word in the Compressed Trie.
	 * 
	 * @param word The word to be searched.
	 * @return True if the word exists in the Trie, false otherwise.
	 */
	public boolean searchTrie(String word) {
		return searchTrieHelper(word, root);
	}

	/**
	 * Helper method for searching a word in the Compressed Trie.
	 * 
	 * @param word The word to be searched.
	 * @param node The current node in the Trie.
	 * @return True if the word exists in the Trie, false otherwise.
	 */
	private boolean searchTrieHelper(String word, CompressedTrieNode node) {
		// base case
		if (word == null || word.isEmpty()) {
			return node.isEndOfWord;
		}

		// finding if we have an edge that might match
		Edge edge = node.getEdgeByFirstChar(word.charAt(0));
		if (edge == null) {
			return false;
		}

		String label = edge.label;

		// if our word matches the edge or part of it
		// recursive step
		if (word.startsWith(label)) {
			String next = word.substring(label.length());
			return searchTrieHelper(next, edge.child);
		} else if (label.startsWith(word)) {
			return edge.child.isEndOfWord && label.equals(word);
		}
		return false;

	}

	/**
	 * Increases the importance of a word in the Compressed Trie.
	 * 
	 * @param word The word whose importance is to be increased.
	 */
	public void addimportance(String word) {
		addimportanceHelper(word, root);
	}

	/**
	 * Helper method for increasing the importance of a word in the Compressed Trie.
	 * 
	 * @param word The word whose importance is to be increased.
	 * @param node The current node in the Trie.
	 */
	private void addimportanceHelper(String word, CompressedTrieNode node) {
		// we reach endofword
		if (word == null || word.isEmpty()) {
			if (node.isEndOfWord) {
				node.importance++;

			}
			return;
		}

		Edge edge = node.getEdgeByFirstChar(word.charAt(0));
		if (edge == null) {// word dosent exits in trie
			return;
		}

		String label = edge.label;

		if (word.startsWith(label)) {
			String next = word.substring(label.length());
			addimportanceHelper(next, edge.child);
		} else {
			return;
		} // word dosent exist
	}

	/**
	 * Collects words starting from a given node and stores them in a MinHeap.
	 * 
	 * @param startPoint The starting node for collection.
	 * @param prefix     The prefix accumulated so far.
	 * @param hSize      The size of the MinHeap.
	 * @param heap       The MinHeap to store collected words.
	 */
	private void collectWords(CompressedTrieNode startPoint, String prefix, int hSize, MinHeap heap) {
		if (startPoint.isEndOfWord) {
			Edge newWord = new Edge(prefix, startPoint);
			newWord.child = startPoint;

			if (!heap.isFull()) {
				heap.insert(newWord);
			} else if (heap.getMin().child.importance < startPoint.importance) {
				heap.removeMin();
				heap.insert(newWord);
			}
		}
		Edge[] edges = startPoint.getAllEdges();
		if (edges == null)
			return;
		for (int i = 0; i < edges.length; i++) {
			Edge edge = edges[i];
			if (edge != null && edge.occupied && edge.child != null) {
				String newPrefix;
				if (prefix.isEmpty()) {
					newPrefix = edge.label;
				} else {
					newPrefix = prefix + edge.label;
				}
				collectWords(edge.child, newPrefix, hSize, heap);
			}

		}

	}

	/**
	 * Finds and prints the top K frequent words with a given prefix.
	 * 
	 * @param prefix The prefix to search for.
	 * @param amount The number of top frequent words to retrieve.
	 */
	public void topKFrequentWordsWithPrefix(String prefix, int amount) {
		CompressedTrieNode prefixNode;

		if (prefix.equals("")) {
			System.out.println("Empty prefix!");
			return;
		}

		if (prefix == null || prefix.isEmpty()) {
			prefixNode = root;
		} else {
			prefixNode = FindPrefix(prefix, root);
		}

		if (prefixNode == null) {
			System.out.println("There is no such prefix");
			return;
		}
		MinHeap children = new MinHeap(amount);

		collectWords(prefixNode, prefix, amount, children);

		if (children.isEmpty()) {
			System.out.println("No words found with prefix: '" + prefix + "'");
			return;
		}

		Edge sorted[] = children.heapSort();

		if (!children.isFull()) {

			System.out.println("there are only " + sorted.length + " words starting with \"" + prefix + "\"");
			System.out
					.println("The top " + sorted.length + " most frequent words starting with \"" + prefix + "\"");
			for (int i = 0; i < sorted.length; i++) {
				System.out.println(sorted[i].toString());
			}

			return;
		}
		System.out.println("The top " + amount + " most frequent words starting with \"" + prefix + "\"");
		for (int i = 0; i < amount; i++) {
			System.out.println(sorted[i].toString());
		}
	}

	/**
	 * Collects the sum of importance and count of words from a given node.
	 * 
	 * @param node     The starting node for collection.
	 * @param sumCount An array where sumCount[0] is the sum of importance and
	 *                 sumCount[1] is the count of words.
	 */
	private void collectSumAndCount(CompressedTrieNode node, int[] sumCount) {
		if (node.isEndOfWord) {
			sumCount[0] += node.importance;
			sumCount[1] += 1;
		}

		Edge[] edges = node.getAllEdges();
		if (edges == null)
			return;

		for (int i = 0; i < edges.length; i++) {
			Edge e = edges[i];
			if (e != null && e.child != null) {
				collectSumAndCount(e.child, sumCount);
			}
		}
	}

	/**
	 * Finds the node corresponding to a given prefix in the Compressed Trie.
	 * 
	 * @param prefix The prefix to search for.
	 * @param node   The current node in the Trie.
	 * @return The node corresponding to the prefix, or null if not found.
	 */
	private CompressedTrieNode FindPrefix(String prefix, CompressedTrieNode node) {
		if (prefix == null || prefix.isEmpty()) {
			return node;
		}

		Edge edge = node.getEdgeByFirstChar(prefix.charAt(0));
		if (edge == null) {
			return null;
		}

		String label = edge.label;
		if (prefix.startsWith(label)) {
			String next = prefix.substring(label.length());
			return FindPrefix(next, edge.child);

		} else if (label.startsWith(prefix)) {
			return edge.child;
		}
		return null;
	}

	/**
	 * Calculates the average frequency of words with a given prefix.
	 * 
	 * @param prefix The prefix to search for.
	 * @return The average frequency of words with the given prefix.
	 */
	public double getAverageFrequencyOfPrefix(String prefix) {
		if (prefix == null)
			return 0.0;

		CompressedTrieNode node = FindPrefix(prefix, root);

		if (node == null)
			return 0.0;

		int[] sumCount = new int[2];

		collectSumAndCount(node, sumCount);

		if (sumCount[1] == 0)
			return 0.0;

		return (double) sumCount[0] / sumCount[1];
	}

	/**
	 * Predicts the next letter based on the given prefix.
	 * 
	 * @param prefix The prefix to base the prediction on.
	 * @return The predicted next letter, or '\0' if no prediction can be made.
	 */
	public char predictNextLetter(String prefix) {
		if (prefix == null) {
			return '\0';
		}
		CompressedTrieNode node = FindPrefix(prefix, root);
		if (node == null) {
			return '\0';
		}
		Edge edges[] = node.getAllEdges();
		if (edges == null || edges.length == 0) {
			return '\0';
		}
		char bestChar = '\0';
		int bestCount = -1;
		for (int i = 0; i < edges.length; i++) {
			if (edges[i] != null && edges[i].child != null && edges[i].label != null && !edges[i].label.isEmpty()) {
				char nextChar = edges[i].label.charAt(0);
				int[] sumC = new int[2];
				collectSumAndCount(edges[i].child, sumC);
				int count = sumC[0];
				if (count > bestCount || (count == bestCount && bestChar != '\0' && nextChar < bestChar)) {

					bestCount = count;
					bestChar = nextChar;
				}
			}
		}

		return bestChar;
	}

}
