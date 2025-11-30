/**
 * Package contains the implementation of the
 * compressed trie, classic trie, Robin Hood hashing, and the
 * text parsing and menu logic for the project.
 */
package ID1369644.ID1377659;

/**
 * Implementation of Robin Hood Hashing for storing edges in a compressed trie.
 * This class provides methods for inserting and searching edges using the Robin
 * Hood
 * hashing technique to minimize probe lengths.
 * 
 * @version 1.0
 * @author Iliada Koumna
 * @author Isabella Maria Nicolaou */
public class RobinHoodHashing {
	/**
	 * The Edge class represents an edge in the compressed trie.
	 * It contains a label, a reference to the child node, and an occupied flag.
	 */
	Edge table[];

	/**
	 * The Edge class represents an edge in the compressed trie.
	 * It contains a label, a reference to the child node, and an occupied flag.
	 */
	int capacity;

	/**
	 * The Edge class represents an edge in the compressed trie.
	 * It contains a label, a reference to the child node, and an occupied flag.
	 */
	int size;

	/**
	 * maxProbeLength keeps track of the maximum probe length in the hash table.
	 */
	int maxProbeLength;

	/**
	 * Constructor to initialize the RobinHoodHashing with default capacity.
	 */
	public RobinHoodHashing() {
		this.capacity = 3;
		this.size = 0;
		this.maxProbeLength = 0;
		this.table = new Edge[capacity];

	}

	/**
	 * Hashes the given label to produce an index in the hash table.
	 * 
	 * @param label The label to be hashed.
	 * @return The computed hash index.
	 */
	private int hash(String label) {
		int sum = 0;
		for (int i = 0; i < label.length(); i++) {
			sum += label.charAt(i) * Math.pow(2, i);
		}
		// if(sum<0)sum=-sum; gia overflow
		return sum % capacity;
	}

	/**
	 * Inserts an edge into the hash table using Robin Hood hashing.
	 * 
	 * @param e The edge to be inserted.
	 */
	public void insert(Edge e) {
		if (e == null || e.label == null)
			return;
		if (size + 1 > capacity * 0.9) {
			rehash();
		}

		int key = hash(e.label);
		int probeLength = 0;
		Edge edge = e;
		for (int i = 0; i < capacity; i++) {
			if (table[key] == null || !table[key].occupied) {
				table[key] = edge;
				table[key].occupied = true;
				size++;
				if (probeLength > maxProbeLength)
					maxProbeLength = probeLength;
				return;

			}
			int curkey = hash(table[key].label);
			int curProbe = (key - curkey + capacity) % capacity;
			if (probeLength > curProbe) {
				Edge temp = table[key];
				table[key] = edge;
				edge = temp;
				probeLength = curProbe;
			}
			key = (key + 1) % capacity;
			probeLength++;
		}
		rehash();
		insert(e);

	}

	/**
	 * Searches for an edge with the given label in the hash table.
	 * 
	 * @param label The label of the edge to search for.
	 * @return The edge if found, otherwise null.
	 */
	public Edge search(String label) {
		if (label == null)
			return null;
		int key = hash(label);
		int probeLength = 0;
		while (probeLength <= maxProbeLength) {
			if (table[key] == null) {
				return null;
			} else if (table[key].occupied && table[key].label.equals(label)) {
				return table[key];

			}
			key = (key + 1) % capacity;
			probeLength++;
		}
		return null;

	}

	/**
	 * Rehashes the hash table to a larger capacity and reinserts all existing
	 * edges.
	 */
	private void rehash() {
		int newCapacity;
		if (capacity == 3)
			newCapacity = 7;
		else if (capacity == 7)
			newCapacity = 11;
		else if (capacity == 11)
			newCapacity = 17;
		else if (capacity == 17)
			newCapacity = 23;
		else
			newCapacity = 29;
		Edge[] oldTable = table;
		table = new Edge[newCapacity];
		capacity = newCapacity;
		size = 0;
		maxProbeLength = 0;
		if (oldTable != null) {
			for (int i = 0; i < oldTable.length; i++) {
				Edge e = oldTable[i];
				if (e != null && e.occupied) {
					insert(e);
				}
			}
		}

	}

	/**
	 * Retrieves the edge that starts with the given character.
	 * 
	 * @param c The starting character of the edge label.
	 * @return The edge if found, otherwise null.
	 */
	public Edge getEdge(char c) {
		for (int i = 0; i < capacity; i++) {
			Edge e = table[i];
			if (e != null && e.occupied && e.label != null && !e.label.isEmpty() && e.label.charAt(0) == c) {
				return e;
			}
		}
		return null;
	}
	  /**
     * Returns all currently stored  edges in the hash table
     * as a dense array.
     *
     * @return an array containing all non-null, occupied edge entries
     *         in the table
     */
	public Edge[] getAllEdges() {
		int c = 0;
		for (int i = 0; i < capacity; i++) {
			Edge e = table[i];
			if (e != null && e.occupied)
				c++;
		}
		Edge[] array = new Edge[c];
		int idx = 0;
		for (int i = 0; i < capacity; i++) {
			Edge e = table[i];
			if (e != null && e.occupied) {
				array[idx++] = e;
			}
		}
		return array;
	}

}
