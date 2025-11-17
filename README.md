
# ΕΠΛ231 - Data Structures & Algorithms: Word Autocompletion & Prediction

## 📘 Project Overview

This university group project for the course **EPL231 - Data Structures and Algorithms** focuses on the implementation and comparative analysis of tree-based data structures for an **automatic word completion and prediction system**.

The core of the project involves building two versions of a **Trie** data structure:
1.  A **Classic Trie** (for experimental comparison)
2.  A **Compressed Trie using hashing** (for the main application)

The system loads a dictionary, updates word importance (frequency) based on a corpus of text, and provides intelligent prefix-based queries such as finding top-K words, calculating average frequency, and predicting the next most likely character.

## 🏗️ Project Structure

### **Part 1: Autocompletion Application using Compressed Trie**

1.  **Dictionary Loading:** A Compressed Trie (with hash maps for children) is built from a dictionary file. Each node includes an `importance` counter, initialized to zero. All words are converted to lowercase.
2.  **Frequency Update:** Processes a text corpus, stripping punctuation from words, and increments the `importance` counter in the Trie for each word found in the dictionary.
3.  **Interactive Menu:** Offers the following functionalities:
    -   **Top-K Suggestions:** `topKFrequentWordsWithPrefix(prefix, k)` - Returns the `k` most important words starting with `prefix`, using a **min-heap** for efficiency.
    -   **Average Frequency:** `getAverageFrequencyOfPrefix(prefix)` - Calculates the average importance of all words starting with `prefix`.
    -   **Next Character Prediction:** `predictNextLetter(prefix)` - Predicts the most likely next character the user will type based on the highest average frequency of child subtrees.

### **Part 2: Experimental Memory Evaluation**

A quantitative comparison of the memory consumption between the **Classic Trie** and the **Compressed Trie**.
-   **Synthetic Dictionary Generation:** Creates artificial dictionaries of varying sizes (`n`) and word length distributions (uniform vs. realistic) to systematically test the data structures.
-   **Memory Measurement:** The memory footprint is calculated theoretically based on the data structures themselves (pointers, characters, integers) rather than using a system profiler, ensuring comparable results.
-   **Results & Analysis:** Results are presented graphically and analyzed to determine under which conditions each data structure is more memory-efficient.

## 🛠️ Implementation Details

### **Data Structures**
-   **Compressed Trie Node:** Uses a **hash map** to store children, where the key is a character and the value is a reference to the child node. 
-   **Classic Trie Node:** For experimental comparison
-   **Min-Heap:** Used for efficiently retrieving the top-K most important words

### **Key Algorithms**
-   **Insertion & Search** in Compressed Trie
-   **Traversal** for prefix-based queries
-   **Min-Heap Management** for Top-K selection
-   **Frequency Analysis** for average and prediction features

### **Constraints**
-   All custom data structures (Trie, Hash Map, Heap, Linked Lists) must be implemented from scratch
-   Use of built-in Java classes like `HashMap`, `HashSet`, `Dictionary`, or `PriorityQueue` is **forbidden** and will result in a zero grade

## 📁 Repository Structure


