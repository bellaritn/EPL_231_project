package project;

public class Trie {
	public static final int alphabet_size = 26;

	private TrieNode root;

	public Trie() {
		root = new TrieNode();
	}

	public boolean search(String word) {

		TrieNode node = root;
		for (int i = 0; i < word.length(); i++) {
			char cur = word.charAt(i);
			if (node.children[cur - 'a'] != null) {
				node = node.children[cur - 'a'];
			} else {
				return false;
			}
		}
		return node.isEndOfWord == 1;

	}

	public void insert(String word) {
		TrieNode node = root;
		for (int i = 0; i < word.length(); i++) {
			char cur = word.charAt(i);
			if (node.children[cur - 'a'] != null) {
				node = node.children[cur - 'a'];
			} else {
				node.children[cur - 'a'] = new TrieNode();
				node = node.children[cur - 'a'];
			}
		}
		node.isEndOfWord = 1;
	}

	void display() {
		displayHelper(root, "");
	}

	static void displayHelper(TrieNode node, String word) {
		if (node.isEndOfWord == 1)
			System.out.println(word);
		for (int i = 0; i < alphabet_size; i++) {
			if (node.children[i] != null) {
				displayHelper(node.children[i], word + (char) (i + 'a'));
			}
		}
	}

	public boolean delete(String key) {
		// case where key isnt in the trie
		if (!search(key))
			return false;
		deleteHelper(root, key, 0);
		// double checks key was deleted
		return !search(key);
	}

	public static boolean deleteHelper(TrieNode node, String key, int depth) {

		if (depth == key.length()) {
			node.isEndOfWord = 0;

			// checks if our key has any children(shouldnt be deleted)
			boolean hasChildren = false;
			for (int i = 0; i < alphabet_size; i++) {
				if (node.children[i] != null) {
					hasChildren = true;
					break;
				}
			}
			return !hasChildren;
		}

		char c = key.charAt(depth);

		if (node.children[c - 'a'] == null) {
			return false;
		}

		boolean shouldDeleteChildren = deleteHelper(node.children[c - 'a'], key, depth + 1);

		if (shouldDeleteChildren) {
			node.children[c - 'a'] = null;

			if (node.isEndOfWord == 1) {
				return false;
			}

			// the word to be deleted is a prefix
			for (int i = 0; i < alphabet_size; i++) {
				if (node.children[i] != null) {
					return false;
				}
			}
			return true;
		}
		return false;
	}

	public static void main(String[] args) {
		System.out.println("=== COMPREHENSIVE TRIE TESTER ===\n");

		Trie trie = new Trie();

		// Test 1: Empty trie operations
		System.out.println("TEST 1: Empty Trie Operations");
		System.out.println("Search empty string: " + trie.search(""));
		System.out.println("Search 'hello' in empty trie: " + trie.search("hello"));
		System.out.println("Delete from empty trie: " + trie.delete("hello"));
		System.out.println("Display empty trie:");
		trie.display();
		System.out.println();

		// Test 2: Basic insertion and search
		System.out.println("TEST 2: Basic Insertion and Search");
		trie.insert("hello");
		System.out.println("Search 'hello' after insertion: " + trie.search("hello"));
		System.out.println("Search 'hell' (prefix): " + trie.search("hell"));
		System.out.println("Search 'helloo' (longer): " + trie.search("helloo"));
		System.out.println("Current words:");
		trie.display();
		System.out.println();

		// Test 3: Insert multiple words
		System.out.println("TEST 3: Multiple Word Insertion");
		trie.insert("world");
		trie.insert("hi");
		trie.insert("hey");
		trie.insert("hell");
		System.out.println("Search 'world': " + trie.search("world"));
		System.out.println("Search 'hi': " + trie.search("hi"));
		System.out.println("Search 'hey': " + trie.search("hey"));
		System.out.println("Search 'hell': " + trie.search("hell"));
		System.out.println("All words:");
		trie.display();
		System.out.println();

//	    // Test 4: Case sensitivity and special characters
//	    System.out.println("TEST 4: Case Sensitivity");
//	    trie.insert("test");
//	    System.out.println("Search 'TEST': " + trie.search("TEST")); // should be false
//	    System.out.println("Search 'Test': " + trie.search("Test")); // should be false
//	    System.out.println("Search 'test': " + trie.search("test")); // should be true
//	    System.out.println();

		// Test 5: Single character words
		System.out.println("TEST 5: Single Character Words");
		trie.insert("a");
		trie.insert("i");
		System.out.println("Search 'a': " + trie.search("a"));
		System.out.println("Search 'i': " + trie.search("i"));
		System.out.println("All words after single char insertion:");
		trie.display();
		System.out.println();

		// Test 6: Delete operations - various cases
		System.out.println("TEST 6: Delete Operations");

		// Case 1: Delete word that doesn't exist
		System.out.println("Delete 'nonexistent': " + trie.delete("nonexistent"));

		// Case 2: Delete standalone word (no prefix/suffix relationships)
		System.out.println("Delete 'world' (standalone): " + trie.delete("world"));
		System.out.println("Search 'world' after deletion: " + trie.search("world"));
		System.out.println("Words after deleting 'world':");
		trie.display();
		System.out.println();

		// Case 3: Delete word that is prefix of another word
		System.out.println("Delete 'hell' (prefix of 'hello'): " + trie.delete("hell"));
		System.out.println("Search 'hell' after deletion: " + trie.search("hell"));
		System.out.println("Search 'hello' after deleting its prefix: " + trie.search("hello"));
		System.out.println("Words after deleting 'hell':");
		trie.display();
		System.out.println();

		// Case 4: Delete word that has another word as prefix
		System.out.println("Insert 'he' to test prefix case:");
		trie.insert("he");
		System.out.println("Search 'he': " + trie.search("he"));
		System.out.println("Search 'hello': " + trie.search("hello"));
		System.out.println("Delete 'hello' (has prefix 'he'): " + trie.delete("hello"));
		System.out.println("Search 'hello' after deletion: " + trie.search("hello"));
		System.out.println("Search 'he' after deleting its longer word: " + trie.search("he"));
		System.out.println("Words after deleting 'hello':");
		trie.display();
		System.out.println();

		// Case 5: Delete single character word
		System.out.println("Delete 'a' (single char): " + trie.delete("a"));
		System.out.println("Search 'a' after deletion: " + trie.search("a"));
		System.out.println("Words after deleting 'a':");
		trie.display();
		System.out.println();

		// Test 7: Complex word relationships
		System.out.println("TEST 7: Complex Word Relationships");
		trie.insert("cat");
		trie.insert("category");
		trie.insert("caterpillar");
		trie.insert("dog");
		trie.insert("dogma");

		System.out.println("Initial complex words:");
		trie.display();

		System.out.println("Delete 'category' (middle of chain): " + trie.delete("category"));
		System.out.println("Search 'category': " + trie.search("category"));
		System.out.println("Search 'cat': " + trie.search("cat"));
		System.out.println("Search 'caterpillar': " + trie.search("caterpillar"));

		System.out.println("Delete 'dog' (prefix of 'dogma'): " + trie.delete("dog"));
		System.out.println("Search 'dog': " + trie.search("dog"));
		System.out.println("Search 'dogma': " + trie.search("dogma"));

		System.out.println("Final words:");
		trie.display();
		System.out.println();

		// Test 8: Empty the trie completely
		System.out.println("TEST 8: Emptying the Trie");
		String[] remainingWords = { "hi", "hey", "he", "i", "cat", "caterpillar", "dogma" };
		for (String word : remainingWords) {
			System.out.println("Delete '" + word + "': " + trie.delete(word));
		}
		System.out.println("Final display (should be empty):");
		trie.display();
		System.out.println("Trie is now empty: " + (trie.search("any") == false));

		// Test 9: Rebuild and test again
		System.out.println("\nTEST 9: Rebuilding Trie");
		trie.insert("java");
		trie.insert("javascript");
		trie.insert("python");
		System.out.println("Rebuilt trie words:");
		trie.display();
		System.out.println("Search 'java': " + trie.search("java"));
		System.out.println("Search 'javascript': " + trie.search("javascript"));

		System.out.println("\n=== ALL TESTS COMPLETED ===");
	}

	private class TrieNode {
		private TrieNode[] children;
		private int isEndOfWord;

		public TrieNode() {
			children = new TrieNode[alphabet_size];
			isEndOfWord = 0;
		}
	}
}