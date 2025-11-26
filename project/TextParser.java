package project;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TextParser {

    private static final String CLEANSER = "[^a-zA-Z0-9]+" ;
    private CompressedTrie trie;

    public TextParser(CompressedTrie trie) {
        this.trie = trie;

    }

    public void loadDictionary(String fileName, char operation) {

        if (operation != 'a' && operation != 'i') {
            System.out.println("ERROR: operation is not supported");
            System.out.println("please enter a: add Data or i : add Importance");
        }

        if (operation == 'a') {
            addData(fileName);
        } else {
            modifyImportance(fileName);
        }

    }

    private void addData(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line;
            while ((line = br.readLine()) != null && line.length() != 0) {
                line = line.trim().toLowerCase();
                trie.insert(line);
            }

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    private void modifyImportance(String fileName) {
        String line;
        String words[];

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            while ((line = br.readLine()) != null) {
                words = line.split(CLEANSER);
                for (String word : words) {
                    word = word.trim().toLowerCase();
                    if (trie.searchTrie(word)) {
                        // add method
                        // we need to add to compressedTrie a method that increases innportance
                        // ex. trie.increaseImportance(word);
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }
    
}
