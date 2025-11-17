package project;

public class MainCompTrie {

	public static void main(String[] args) {
		System.out.println("=== COMPRESSED TRIE TESTER ===\n");

		// Test 1: Basic insertion and search
		System.out.println("TEST 1: Basic Insertion and Search");
		CompressedTrie trie1 = new CompressedTrie();
		trie1.insert("cat");
		trie1.insert("car");
		trie1.insert("cab");

		testSearch(trie1, "cat", true, "Existing word 'cat'");
		testSearch(trie1, "car", true, "Existing word 'car'");
		testSearch(trie1, "cab", true, "Existing word 'cab'");
		testSearch(trie1, "ca", false, "Prefix 'ca' (not inserted)");
		testSearch(trie1, "c", false, "Prefix 'c' (not inserted)");
		testSearch(trie1, "dog", false, "Non-existing word");
		System.out.println();

		// Test 2: Empty string and single character words
		System.out.println("TEST 2: Edge Cases - Single Characters and Empty");
		CompressedTrie trie2 = new CompressedTrie();
		trie2.insert("a");
		trie2.insert("i");
		trie2.insert("");

		testSearch(trie2, "a", true, "Single character 'a'");
		testSearch(trie2, "i", true, "Single character 'i'");
		testSearch(trie2, "", true, "Empty string");
		testSearch(trie2, "b", false, "Non-existing single character");
		System.out.println();

		// Test 3: Prefix relationships
		System.out.println("TEST 3: Prefix Relationships");
		CompressedTrie trie3 = new CompressedTrie();
		trie3.insert("program");
		trie3.insert("programming");
		trie3.insert("programmer");
		trie3.insert("progress");

		testSearch(trie3, "program", true, "Base word");
		testSearch(trie3, "programming", true, "Extended word");
		testSearch(trie3, "programmer", true, "Related word");
		testSearch(trie3, "progress", true, "Different branch");
		testSearch(trie3, "pro", false, "Prefix not inserted");
		testSearch(trie3, "programm", false, "Partial word not inserted");
		System.out.println();

		// Test 4: Case where words share common prefixes (testing case 3 in insertion)
		System.out.println("TEST 4: Shared Prefixes");
		CompressedTrie trie4 = new CompressedTrie();
		trie4.insert("hello");
		trie4.insert("heat");
		trie4.insert("heap");
		trie4.insert("heal");

		testSearch(trie4, "hello", true, "Word with different suffix");
		testSearch(trie4, "heat", true, "Word in shared branch");
		testSearch(trie4, "heap", true, "Another shared branch word");
		testSearch(trie4, "heal", true, "Third shared branch word");
		testSearch(trie4, "he", false, "Common prefix not inserted");
		testSearch(trie4, "hea", false, "Partial prefix not inserted");
		System.out.println();

		// Test 5: Testing the case where one word is prefix of another (testing case 1
		// in insertion)
		System.out.println("TEST 5: Word as Prefix of Another");
		CompressedTrie trie5 = new CompressedTrie();
		trie5.insert("ant");
		trie5.insert("antenna");

		testSearch(trie5, "ant", true, "Shorter word");
		testSearch(trie5, "antenna", true, "Longer word containing shorter");
		testSearch(trie5, "ante", false, "Non-existing intermediate");
		System.out.println();

		// Test 6: Complex overlapping patterns
		System.out.println("TEST 6: Complex Overlapping Patterns");
		CompressedTrie trie6 = new CompressedTrie();
		trie6.insert("test");
		trie6.insert("testing");
		trie6.insert("tested");
		trie6.insert("tester");
		trie6.insert("team");
		trie6.insert("tea");
		trie6.insert("teach");

		testSearch(trie6, "test", true, "Base test word");
		testSearch(trie6, "testing", true, "Test extension 1");
		testSearch(trie6, "tested", true, "Test extension 2");
		testSearch(trie6, "tester", true, "Test extension 3");
		testSearch(trie6, "team", true, "Different branch");
		testSearch(trie6, "tea", true, "Tea branch");
		testSearch(trie6, "teach", true, "Teach branch");
		testSearch(trie6, "te", false, "Partial not inserted");
		testSearch(trie6, "testi", false, "Incomplete word");
		System.out.println();

		// Test 7: Duplicate insertions (should handle gracefully)
		System.out.println("TEST 7: Duplicate Insertions");
		CompressedTrie trie7 = new CompressedTrie();
		trie7.insert("java");
		trie7.insert("java");
		trie7.insert("java");

		testSearch(trie7, "java", true, "Word inserted multiple times");
		testSearch(trie7, "jav", false, "Prefix of duplicate");
		System.out.println();

		// Test 8: Mixed length words
		System.out.println("TEST 8: Mixed Length Words");
		CompressedTrie trie8 = new CompressedTrie();
		trie8.insert("a");
		trie8.insert("abc");
		trie8.insert("abcdef");
		trie8.insert("abcde");
		trie8.insert("ab");

		testSearch(trie8, "a", true, "Single character");
		testSearch(trie8, "ab", true, "Two characters");
		testSearch(trie8, "abc", true, "Three characters");
		testSearch(trie8, "abcde", true, "Five characters");
		testSearch(trie8, "abcdef", true, "Six characters");
		testSearch(trie8, "abcd", false, "Non-existing four characters");
		System.out.println();

		// Test 9: Words that might cause edge label splitting
		System.out.println("TEST 9: Edge Label Splitting Scenarios");
		CompressedTrie trie9 = new CompressedTrie();
		// Insert in different order to test various splitting scenarios
		trie9.insert("xyz");
		trie9.insert("xylophone");
		trie9.insert("xenon");
		trie9.insert("xerox");

		testSearch(trie9, "xyz", true, "XYZ word");
		testSearch(trie9, "xylophone", true, "Xylophone word");
		testSearch(trie9, "xenon", true, "Xenon word");
		testSearch(trie9, "xerox", true, "Xerox word");
		testSearch(trie9, "xe", false, "Non-existing prefix");
		testSearch(trie9, "xy", false, "Non-existing prefix");
		System.out.println();

		// Test 10: Empty trie
		System.out.println("TEST 10: Empty Trie");
		CompressedTrie trie10 = new CompressedTrie();

		testSearch(trie10, "anything", false, "Search in empty trie");
		testSearch(trie10, "", false, "Empty string in empty trie");
		System.out.println();

		System.out.println("=== ALL TESTS COMPLETED ===");
	}

	private static void testSearch(CompressedTrie trie, String word, boolean expected, String description) {
		boolean result = trie.search(word);
		String status = (result == expected) ? "PASS" : "FAIL";
		System.out.printf("[%s] %s - Search '%s': expected %s, got %s%n", status, description, word, expected, result);
	}
}
