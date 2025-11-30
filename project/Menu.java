/**
 * Package contains the implementation of the
 * compressed trie, classic trie, Robin Hood hashing, and the
 * text parsing and menu logic for the project.
 */
package ID1369644.ID1377659;


import java.util.Scanner;
/**
 * Menu class to handle user interaction and file parsing for the Compressed Trie.
 * It provides options to find the K most frequent words with a given prefix,
 * calculate the average frequency of a prefix, and predict the next letter in a sequence.
 * 
 * @version 1.0
 * @author Iliada Koumna
 * @author Isabella Maria Nicolaou */
public class Menu {

    /**
     * Parses the input files to load words and their importance into the trie.
     * 
     * @param file1 The file containing words to be added to the trie.
     * @param file2 The file containing importance values for the words.
     * @param trie  The CompressedTrie instance to populate.
     */
    private static void parseFiles(String file1, String file2, CompressedTrie trie) {
        TextParser tp = new TextParser(trie);

        System.out.println("\nLoading words from: " + file1);
        tp.loadDictionary(file1, 'a');
        System.out.println("Succesfully loaded words");

        System.out.println("\nLoading importance from: " + file2);
        tp.loadDictionary(file2, 'i');
        System.out.println("Succesfully updated inportance");
    }

    /**
     * Handles user interaction for selecting operations on the Compressed Trie.
     * 
     * @param trie The CompressedTrie instance to operate on.
     * @param scan The Scanner instance for user input.
     */
    private static void userInteraction(CompressedTrie trie, Scanner scan) {
        System.out.println();
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Please select the operation you would like:");
        System.out.println("  1. The K most frequent words with chosen prefix.");
        System.out.println("  2. The average frequency of chosen prefix.");
        System.out.println("  3. Predict next letter in a sequence");
        System.out.println("  4. Exit.");
        String input = scan.next();
        int option;

        try {
            option = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Make sure to choose the number of the operation you would like!!");
            System.out.println(input + " is not a valid integer");
            userInteraction(trie, scan);
            return;
        }

        String prefix;
        switch (option) {
            case 1:
                int k;
                prefix = getPrefix(scan);
                while (true) {
                    System.out.println("Please give the number of words you would like: ");
                    input = scan.next();
                    try {
                        k = Integer.parseInt(input);
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println(input + " is not a valid integer");
                    }
                }
                trie.topKFrequentWordsWithPrefix(prefix, k);
                userInteraction(trie, scan);
                break;
            case 2:
                prefix = getPrefix(scan);
                double frequency = trie.getAverageFrequencyOfPrefix(prefix);
                System.out.println("The avarage frequency of the prefix: " + prefix + " is " + frequency);
                userInteraction(trie, scan);
                break;
            case 3:
                prefix = getPrefix(scan);
                char next = trie.predictNextLetter(prefix);
                System.out.println("The most likely character to follow " + prefix + " is " + next);
                userInteraction(trie, scan);
                break;

            case 4:
                return;
            default:
                System.out.println("The number you have choen does not correspond to any current options");
                System.out.println("Make sure to choose the number of the operation you would like!!");
                userInteraction(trie, scan);
                break;
        }

    }

    /**
     * Gets a valid prefix from the user.
     * 
     * @param scan The Scanner instance for user input.
     * @return A valid prefix string.
     */
    private static String getPrefix(Scanner scan) {
        System.out.println("Give the prefix you would like to examine: ");
        String prefix = scan.next();
        prefix = prefix.toLowerCase();
        boolean isValidPrefix = true;
        for (int i = 0; i < prefix.length(); i++) {
            if (prefix.charAt(i) < 'a' || prefix.charAt(i) > 'z') {
                isValidPrefix = false;
            }
        }
        while (!isValidPrefix) {
            System.out.println("That is not a valid prefix!");
            System.out.println("Please make sure your input doesent contain numbers or special characters");
            System.out.println("Give the prefix you would like to examine: ");
            prefix = scan.next();
            isValidPrefix = true;
            for (int i = 0; i < prefix.length(); i++) {
                if (prefix.charAt(i) < 'a' || prefix.charAt(i) > 'z') {
                    isValidPrefix = false;
                }
            }
        }
        return prefix;
    }

    /**
     * The main method to run the Menu program.
     * 
     * @param args Command line arguments: addWords.txt countFrequency.txt
     */
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        if (args.length != 2) {
            System.out.println("Incorrect command line arguments format!");
            System.out.println("Correct format: java Menu addWords.txt countFrequency.txt");
            System.exit(-1);
        }

        String addWords, countFrequency;
        addWords = args[0];
        countFrequency = args[1];

        if (!(addWords.endsWith(".txt") && countFrequency.endsWith(".txt"))) {
            System.out.println("Make sure the files are valid .txt files");
            System.out.println("Correct format: java Menu addWords.txt countFrequency.txt");
            System.exit(-1);
        }

        CompressedTrie trie = new CompressedTrie();

        parseFiles(addWords, countFrequency, trie);

        
        userInteraction(trie, scan);

        System.out.println("The program has ended!");
        scan.close();
    }
}
