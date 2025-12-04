/**
 * Package contains the implementation of the
 * compressed trie, classic trie, Robin Hood hashing, and the
 * text parsing and menu logic for the project.
 */
package ID1369644ID1377659;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
/**
 * This class is responsible for parsing text files and loading data into the CompressedTrie.
 * It supports two main operations:
 * 1. Adding words to the trie from a specified text file.
 * 2. Modifying the importance of existing words in the trie based on another text file.
 * The class uses BufferedReader to read files line by line, processes each line to extract words,
 * and interacts with the CompressedTrie to insert words or update their importance.
 * 
 * @version 1.0
 * @author Iliada Koumna
 * @author Isabella Maria Nicolaou */


public class TextParser {

    /**
     * A regex pattern to clean non-alphanumeric characters from words.
     * Used in the modifyImportance method to split lines into words.
     */
    private static final String CLEANSER = "[^a-zA-Z0-9]+";

    /**
     * The CompressedTrie instance where words will be added or modified.
     */
    private CompressedTrie trie;

    /**
     * The Trie instance where words will be added or modified.
     */
    private Trie classictrie;

    /**
     * Constructor to initialize the TextParser with a CompressedTrie instance.
     * 
     * @param trie The CompressedTrie instance to be used for adding words and
     *             modifying importance.
     */
    public TextParser(CompressedTrie trie) {
        this.trie = trie;
        this.classictrie=null;
    }
    public TextParser(Trie classictrie) {
    	this.classictrie= classictrie;
    	this.trie=null;
    }
    /**
     * Loads a dictionary from a specified file and performs the given operation.
     * 
     * @param fileName  The name of the file containing words to be processed.
     * @param operation The operation to perform: 'a' for adding words, 'i' for
     *                  modifying importance.
     */
    public void loadDictionary(String fileName, char operation) {

        if (operation != 'a' && operation != 'i' && operation!='e') {
            System.out.println("ERROR: operation is not supported");
            System.out.println("please enter a: add Data or i : add Importance");
        }
        if (operation == 'a' || operation == 'i') {
            if (trie == null) {
                System.out.println("ERROR: CompressedTrie is not initialized.");
                return;
            }

        if (operation == 'a') {
            addData(fileName);
        } 
        else {
        
            modifyImportance(fileName);
        }
        return;

    }
        if (operation == 'e') {
            if (classictrie == null) {
                System.out.println("ERROR: classic Trie is not initialized.");
                return;
            }
            addData2(fileName);
        }
    }
        

    /**
     * Adds words from the specified file to the CompressedTrie.
     * 
     * @param fileName The name of the file containing words to be added.
     */
    private void addData(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line;
            while ((line = br.readLine()) != null && line.length() != 0) {
                line = line.trim().toLowerCase();
                boolean isValid = true;
                for (int i = 0; i < line.length(); i++) {
                    if (line.charAt(i) > 'z' || line.charAt(i) < 'a')
                        isValid = false;
                }
                if (isValid) {
                    trie.insert(line);
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }
    private void addData2(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line;
            while ((line = br.readLine()) != null && line.length() != 0) {
                line = line.trim().toLowerCase();
                boolean isValid = true;
                for (int i = 0; i < line.length(); i++) {
                    if (line.charAt(i) > 'z' || line.charAt(i) < 'a')
                        isValid = false;
                }
                if (isValid) {
                    classictrie.insert(line);
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    /**
     * Modifies the importance of words in the CompressedTrie based on the specified
     * file.
     * 
     * @param fileName The name of the file containing words whose importance will
     *                 be updated.
     */
   private void modifyImportance(String fileName) {
        String line;
        String words[];

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            while ((line = br.readLine()) != null) {
                words = line.split(CLEANSER);
                for (String word : words) {
                    word = word.trim().toLowerCase();
                    if (trie.searchTrie(word)) {
                        trie.addimportance(word);
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }


}
