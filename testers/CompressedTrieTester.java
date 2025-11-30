package testers;

import project.CompressedTrie;

public class CompressedTrieTester {
    public static void main(String[] args) {
        System.out.println("=== COMPRESSED TRIE TOP-K FREQUENT WORDS TESTER ===\n");
        
        // Test 1: Basic top-k functionality
        System.out.println("TEST 1: Basic Top-K Functionality");
        testBasicTopK();
        
        // Test 2: Edge cases
        System.out.println("\nTEST 2: Edge Cases");
        testEdgeCases();
        
        // Test 3: Multiple words with same prefix
        System.out.println("\nTEST 3: Multiple Words with Same Prefix");
        testMultipleWordsSamePrefix();
        
        // Test 4: Empty and non-existent prefixes
        System.out.println("\nTEST 4: Empty and Non-existent Prefixes");
        testEmptyAndNonExistentPrefixes();
        
        // Test 5: Large k values
        System.out.println("\nTEST 5: Large K Values");
        testLargeKValues();
        
        System.out.println("\n=== ALL TESTS COMPLETED ===");
    }
    
    private static void testBasicTopK() {
        CompressedTrie trie = new CompressedTrie();
        
        // Insert words
        String[] words = {"apple", "application", "ape", "apt", "banana", "band", "cat"};
        for (String word : words) {
            trie.insert(word);
        }
        
        // Add importance (simulate frequencies)
        trie.addimportance("apple");
        trie.addimportance("apple");
        trie.addimportance("apple"); // apple: 3
        trie.addimportance("application");
        trie.addimportance("application"); // application: 2
        trie.addimportance("ape"); // ape: 1
        trie.addimportance("apt");
        trie.addimportance("apt");
        trie.addimportance("apt");
        trie.addimportance("apt"); // apt: 4
        trie.addimportance("banana"); // banana: 1
        trie.addimportance("band");
        trie.addimportance("band"); // band: 2
        
        System.out.println("Testing prefix 'ap':");
        trie.topKFrequentWordsWithPrefix("ap", 3);
        
        System.out.println("\nTesting prefix 'app':");
        trie.topKFrequentWordsWithPrefix("app", 2);
        
        System.out.println("\nTesting prefix 'ba':");
        trie.topKFrequentWordsWithPrefix("ba", 2);
    }
    
    private static void testEdgeCases() {
        CompressedTrie trie = new CompressedTrie();
        
        // Single word
        trie.insert("test");
        trie.addimportance("test");
        trie.addimportance("test");
        
        System.out.println("Single word test:");
        trie.topKFrequentWordsWithPrefix("te", 5);
        
        // Empty prefix
        System.out.println("\nEmpty prefix test:");
        trie.topKFrequentWordsWithPrefix("", 3);
        
        // Exact word match
        System.out.println("\nExact word match test:");
        trie.topKFrequentWordsWithPrefix("test", 2);
    }
    
    private static void testMultipleWordsSamePrefix() {
        CompressedTrie trie = new CompressedTrie();
        
        // Insert programming-related words
        String[] programmingWords = {
            "java", "javascript", "javafx", "javadoc",
            "python", "pygame", "pytest", "pylint",
            "code", "coder", "coding", "codebase"
        };
        
        for (String word : programmingWords) {
            trie.insert(word);
        }
        
        // Add varying importance levels
        trie.addimportance("java");
        trie.addimportance("java");
        trie.addimportance("java"); // java: 3
        trie.addimportance("javascript");
        trie.addimportance("javascript"); // javascript: 2
        trie.addimportance("javafx"); // javafx: 1
        trie.addimportance("javadoc");
        trie.addimportance("javadoc");
        trie.addimportance("javadoc"); // javadoc: 3
        
        trie.addimportance("python");
        trie.addimportance("python"); // python: 2
        trie.addimportance("pygame"); // pygame: 1
        trie.addimportance("pytest"); // pytest: 1
        
        trie.addimportance("code");
        trie.addimportance("code");
        trie.addimportance("code"); // code: 3
        trie.addimportance("coder"); // coder: 1
        trie.addimportance("coding"); // coding: 1
        
        System.out.println("Testing 'java' prefix:");
        trie.topKFrequentWordsWithPrefix("java", 4);
        
        System.out.println("\nTesting 'py' prefix:");
        trie.topKFrequentWordsWithPrefix("py", 3);
        
        System.out.println("\nTesting 'cod' prefix:");
        trie.topKFrequentWordsWithPrefix("cod", 3);
    }
    
    private static void testEmptyAndNonExistentPrefixes() {
        CompressedTrie trie = new CompressedTrie();
        
        trie.insert("hello");
        trie.insert("world");
        trie.addimportance("hello");
        
        System.out.println("Non-existent prefix test:");
        trie.topKFrequentWordsWithPrefix("xyz", 3);
        
        System.out.println("\nEmpty trie test:");
        CompressedTrie emptyTrie = new CompressedTrie();
        emptyTrie.topKFrequentWordsWithPrefix("test", 2);
        
        System.out.println("\nPrefix longer than any word:");
        trie.topKFrequentWordsWithPrefix("helloworld", 2);
    }
    
    private static void testLargeKValues() {
        CompressedTrie trie = new CompressedTrie();
        
        // Insert words
        String[] words = {"a", "ab", "abc", "abcd", "abcde", "abcdef"};
        for (String word : words) {
            trie.insert(word);
            // Add some importance
            trie.addimportance(word);
            if (word.length() > 2) {
                trie.addimportance(word); // Extra importance for longer words
            }
        }
        
        System.out.println("K larger than available words:");
        trie.topKFrequentWordsWithPrefix("abc", 10);
        
        System.out.println("\nK equal to available words:");
        trie.topKFrequentWordsWithPrefix("ab", 4);
        
        System.out.println("\nK = 1 (only top word):");
        trie.topKFrequentWordsWithPrefix("a", 1);
    }
    
    // Additional test for search functionality
    private static void testSearchFunctionality() {
        System.out.println("\n=== ADDITIONAL SEARCH FUNCTIONALITY TEST ===");
        
        CompressedTrie trie = new CompressedTrie();
        
        trie.insert("programming");
        trie.insert("programmer");
        trie.insert("progress");
        
        System.out.println("Search 'programming': " + trie.searchTrie("programming"));
        System.out.println("Search 'program': " + trie.searchTrie("program"));
        System.out.println("Search 'progress': " + trie.searchTrie("progress"));
        System.out.println("Search 'nonexistent': " + trie.searchTrie("nonexistent"));
    }
    
    // Test importance accumulation
    private static void testImportanceAccumulation() {
        System.out.println("\n=== IMPORTANCE ACCUMULATION TEST ===");
        
        CompressedTrie trie = new CompressedTrie();
        trie.insert("test");
        
        // Add importance multiple times
        for (int i = 0; i < 5; i++) {
            trie.addimportance("test");
        }
        
        System.out.println("Testing word with importance 5:");
        trie.topKFrequentWordsWithPrefix("te", 1);
    }
}
