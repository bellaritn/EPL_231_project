package project;

import java.util.Scanner;

public class Menu {

    public static void parseFiles(String file1, String file2, CompressedTrie trie) {
        TextParser tp = new TextParser(trie);

        tp.loadDictionary(file1, 'a');
        System.out.println("Succesfully loaded words");

        tp.loadDictionary(file2, 'i');
        System.out.println("Succesfully updated inportance");
    }

    public static void userInteraction(CompressedTrie trie) {
        Scanner scan = new Scanner(System.in);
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
            userInteraction(trie);
            return;
        }

        String prefix = getPrefix();
        switch (option) {
            case 1:
                int k;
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
                userInteraction(trie);
                break;
            case 2:
                trie.getAverageFrequencyOfPrefix(prefix);
                userInteraction(trie);
                break;
            case 3:
                trie.predictNextLetter(prefix);
                userInteraction(trie);
                break;
            case 4:
                scan.close();
                return;
            default:
                System.out.println("The number you have choen does not correspond to any current options");
                System.out.println("Make sure to choose the number of the operation you would like!!");
                userInteraction(trie);
                break;
        }

    }

    }

    private static String getPrefix() {
        Scanner scan = new Scanner(System.in);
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
        scan.close();
        return prefix;
    }

    public static void main(String[] args) {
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

        System.out.println();
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        userInteraction(trie);

        System.out.println("The program has ended!");
    }
}
