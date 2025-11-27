package project;

public class RobinHoodHashing {
	Edge table[];
	int capacity;
	int size;
	int maxProbeLength;

	public RobinHoodHashing() {
		this.capacity = 3;
		this.size = 0;
		this.maxProbeLength = 0;
		this.table = new Edge[capacity];

	}

	private int hash(String label) {
		int sum = 0;
		for (int i = 0; i < label.length(); i++) {
			sum += label.charAt(i) * Math.pow(2, i);
		}
		// if(sum<0)sum=-sum; gia overflow
		return sum % capacity;
	}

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

	public Edge getEdge(char c) {
		for (int i = 0; i < capacity; i++) {
			Edge e = table[i];
			if (e != null && e.occupied && e.label != null && !e.label.isEmpty() && e.label.charAt(0) == c) {
				return e;
			}
		}
		return null;
	}
		public Edge[] getAllEdges() {
	    int c = 0;
	    for (int i = 0; i < capacity; i++) {
	        Edge e = table[i];
	        if (e != null && e.occupied) c++;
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
