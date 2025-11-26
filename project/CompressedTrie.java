package project;

import project.CompressedTrieNode;

public class CompressedTrie {
	CompressedTrieNode root; // Η ρίζα του δέντρου

	public CompressedTrie() {
		root = new CompressedTrieNode();
	}

	public void insert(String word) {
		insertHelper(word, root);
	}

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
		// case 2

		if (word.startsWith(label)) {
			String rest = word.substring(label.length());
			insertHelper(rest, edge.child);
			return;
		}

		// case 1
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

		// case 3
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
		// case4
		CompressedTrieNode newChild = new CompressedTrieNode();
		newChild.isEndOfWord = true;
		node.insertEdge(new Edge(word, newChild));
	}

	public boolean searchTrie(String word) {
		return searchHelper(word, root);
	}

	private boolean searchHelper(String word, CompressedTrieNode node) {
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
			return searchHelper(next, edge.child);
		} else if (label.startsWith(word)) {
			return edge.child.isEndOfWord && label.equals(word);
		}
		return false;
	}

			public void addimportance(String word) {
				addimportanceHelper(word, root);
				

			}
			public void  addimportanceHelper(String word, CompressedTrieNode node) {
				// we reach endofword
				if (word == null || word.isEmpty()) {
					if(node.isEndOfWord) {
						  node.importance++;   
						
				}
					return;
				}
				

				Edge edge = node.getEdgeByFirstChar(word.charAt(0));
				if (edge == null) {//word dosent exits in trie
				return;
				}

				String label = edge.label;

				if (word.startsWith(label)) {
				String next = word.substring(label.length());
				addimportanceHelper(next,edge.child);
				}else {
					return;
					}//word dosent exist
				}
	

	public void topKFrequentWordsWithPrefix(String prefix, int amount) {
		CompressedTrieNode pref =FindPrefix(prefix,root);
		if(pref==null){
			System.out.println("There is no such prefix");
			return;
		}

		
		

	}

	private CompressedTrieNode FindPrefix(String prefix, CompressedTrieNode node){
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
			if(label.equals(prefix)){
			return node;
			}
		}
		return null;
	}

	public double getAverageFrequencyOfPrefix(String prefix) {
		return (0.0);
	}

	public char predictNextLetter(String prefix) {
		return 'a';
	}

}