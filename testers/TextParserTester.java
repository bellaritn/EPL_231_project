package testers;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;

public class TextParserTester {
    
    public static void main(String[] args) {
        // Test 1: Basic functionality test
        System.out.println("=== Test 1: Basic TextParser Functionality ===");
        testBasicFunctionality();
        
        // Test 2: File operations test
        System.out.println("\n=== Test 2: File Operations ===");
        testFileOperations();
        
        // Test 3: Error handling test
        System.out.println("\n=== Test 3: Error Handling ===");
        testErrorHandling();
        
        // Test 4: Regex cleanser test
        System.out.println("\n=== Test 4: Regex Cleanser Test ===");
        testRegexCleanser();
    }
    
    private static void testBasicFunctionality() {
        try {
            CompressedTrie trie = new CompressedTrie();
            TextParser parser = new TextParser(trie);
            
            // Create test files
            createTestFile("test_dictionary.txt", 
                "apple\nbanana\ncherry\ndate\nelderberry\n");
                
            createTestFile("test_importance.txt",
                "apple banana cherry\napple date\nelderberry apple banana\n");
            
            // Test adding data
            System.out.println("Testing add operation...");
            parser.loadDictionary("test_dictionary.txt", 'a');
            
            // Test modifying importance
            System.out.println("Testing importance modification...");
            parser.loadDictionary("test_importance.txt", 'i');
            
            // Clean up test files
            new File("test_dictionary.txt").delete();
            new File("test_importance.txt").delete();
            
            System.out.println("Basic functionality test: PASSED");
            
        } catch (Exception e) {
            System.out.println("Basic functionality test: FAILED - " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void testFileOperations() {
        try {
            CompressedTrie trie = new CompressedTrie();
            TextParser parser = new TextParser(trie);
            
            // Test with different file contents
            createTestFile("test_words.txt",
                "hello world\n" +
                "java programming\n" +
                "data structures\n" +
                "algorithms\n" +
                "compressed trie\n");
            
            System.out.println("Testing file reading...");
            parser.loadDictionary("test_words.txt", 'a');
            
            // Test importance file with special characters
            createTestFile("test_special_chars.txt",
                "hello, world!\n" +
                "java.programming; \n" +
                "data_structures-algorithms\n" +
                "compressed(trie)\n");
            
            System.out.println("Testing file with special characters...");
            parser.loadDictionary("test_special_chars.txt", 'i');
            
            // Clean up
            new File("test_words.txt").delete();
            new File("test_special_chars.txt").delete();
            
            System.out.println("File operations test: PASSED");
            
        } catch (Exception e) {
            System.out.println("File operations test: FAILED - " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void testErrorHandling() {
        try {
            CompressedTrie trie = new CompressedTrie();
            TextParser parser = new TextParser(trie);
            
            // Test 1: Invalid operation
            System.out.println("Testing invalid operation...");
            parser.loadDictionary("nonexistent.txt", 'x');
            
            // Test 2: Non-existent file
            System.out.println("Testing non-existent file...");
            parser.loadDictionary("nonexistent_file_12345.txt", 'a');
            
            // Test 3: Empty file
            createTestFile("empty_file.txt", "");
            System.out.println("Testing empty file...");
            parser.loadDictionary("empty_file.txt", 'a');
            new File("empty_file.txt").delete();
            
            System.out.println("Error handling test: PASSED");
            
        } catch (Exception e) {
            System.out.println("Error handling test: FAILED - " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void testRegexCleanser() {
        System.out.println("Testing regex cleanser pattern: [^a-zA-Z0-9]+");
        
        String[] testCases = {
            "hello,world",
            "java.programming",
            "data_structures",
            "algorithms!",
            "test-case",
            "word1,word2;word3",
            "multiple    spaces",
            "mixed!@#$%characters"
        };
        
        for (String testCase : testCases) {
            String[] words = testCase.split("[^a-zA-Z0-9]+");
            System.out.println("Input: \"" + testCase + "\" -> Output: " + Arrays.toString(words));
        }
        
        // Test edge cases
        System.out.println("\nTesting edge cases:");
        String edgeCase1 = ",,,test,,,word,,,";
        String edgeCase2 = "!!!";
        String edgeCase3 = "normal";
        
        System.out.println("Edge case 1: \"" + edgeCase1 + "\" -> " + Arrays.toString(edgeCase1.split("[^a-zA-Z0-9]+")));
        System.out.println("Edge case 2: \"" + edgeCase2 + "\" -> " + Arrays.toString(edgeCase2.split("[^a-zA-Z0-9]+")));
        System.out.println("Edge case 3: \"" + edgeCase3 + "\" -> " + Arrays.toString(edgeCase3.split("[^a-zA-Z0-9]+")));
    }
    
    private static void createTestFile(String fileName, String content) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.print(content);
        } catch (IOException e) {
            System.out.println("Error creating test file: " + fileName);
            e.printStackTrace();
        }
    }
    
}
