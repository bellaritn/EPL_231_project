package project;

public class SinglyLinkedList {

	protected Node head; // Κόμβος κεφαλή της λίστας

	public SinglyLinkedList() {
		head = null;
	}

	public void insert(Edge edge) {
		Node temp = new Node(edge);
		if (head == null || edge.label.compareTo(head.edge.label) <= 0) {
			
			temp.next = head;
			head = temp;
			
			return;
		}
		Node current = head;
		while (current.next != null && current.next.edge.label.compareTo(edge.label) < 0) {
			current = current.next;
			Node newNode = new Node(edge);
			newNode.next = current.next;
			current.next = newNode;
		}
	}

	public Edge getEdge(char c) {
		Node temp = head;
		while (temp != null) {
			if (temp.edge != null &&   temp.edge.label != null &&temp.edge.label.charAt(0) == c && !temp.edge.label.isEmpty()){
				return temp.edge;
			}
				temp = temp.next;
			}
		
		return null;
	}

//	public boolean isEmpty() {
//		if (head == null)
//			return true;
//		return false;
//	}

//	public void insertFront(int value) {
//		Node temp = new Node(value);
//		if (isEmpty())
//			head = temp;
//		else {
//			temp.next = head;
//			head = temp;
//		}
//	}
//
//	public void insertLast(int value) {
//		if (isEmpty()) {
//			insertFront(value);
//			return;
//		}
//		Node temp = head;
//		while (temp.next != null)
//			temp = temp.next;
//		temp.next = new Node(value);
//	}
//
//	public void insertSorted(int value) {
//		if (isEmpty() || value <= head.data) {
//			insertFront(value);
//			return;
//		}
//		Node current = head;
//		while (current.next != null && current.next.data < value)
//			current = current.next;
//		Node newNode = new Node(value);
//		newNode.next = current.next;
//		current.next = newNode;
//	}
//
//	public void deleteNode(int value) {
//		if (isEmpty())
//			return;
//		if (head.data == value) {
//			head = head.next;
//			return;
//		}
//		Node current = head;
//		while (current.next != null && current.next.data != value)
//			current = current.next;
//		if (current.next != null)
//			current.next = current.next.next;
//	}
//
//	public boolean findNode(int value) {
//		Node current = head;
//		while (current != null) {
//			if (current.data == value)
//				return true;
//			current = current.next;
//		}
//		return false;
//	}
//
//	public String toString() {
//		if (isEmpty())
//			return "null";
//		StringBuilder sb = new StringBuilder();
//		Node current = head;
//		while (current != null) {
//			sb.append(current.data);
//			if (current.next != null)
//				sb.append(" → ");
//			current = current.next;
//		}
//		sb.append(" → null");
//		return sb.toString();
//	}

	protected class Node {
		Edge edge; // Το στοιχείο που βρίσκεται στον κόμβο
		Node next; // Δείκτης στον επ. κόμβο της λίστας

		Node(Edge edge) {
			this.edge = edge;
			next = null;
		}
	}
}
