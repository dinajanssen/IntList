package intlist;

import java.util.stream.IntStream;

/**
 * Elke instantie van deze klasse slaat een reeks int-waarden op. 
 */
public class IntList {
	/**
	 * 

	 * 
	 * @representationObject
	 */
	private Node head;
	/**
	 * @pre | head != null
	 * 
	 * @return
	 */
	public int getLength() {
		if (head == null) {
			return 0;
		}
		int counter = 1;
		Node node = head;
		while (node.next != null) {
			counter += 1;
		}
		return counter;
	}
	/**
	 * @pre | ind >= 0 && ind < getLength() 
	 * 
	 */
	
	public int intAt(int ind) {
		Node node = head;
		for (int i =0; i<ind; i++) {
			node = node.next;
		}
		return node.value;
	}
	
	/**
	 * 
	 * @post | result != null
	 * @post | result.length == getLength()
	 */
	public int[] getElements() {
		int[] result = new int[getLength()];
		Node node = head;
		for (int i=0; i<getLength(); i++) {
			result[i] = node.value;
			node = node.next;
		}
		return result.clone();
	}
	
	public IntList (int[] elements) {
		if (elements == null) {
			throw new IllegalArgumentException();
		}
		//if(IntStream.range(0, elements.length).anyMatch(i-> elements[i] == null)) {
			//throw new IllegalArgumentException();
		//}
		Node head = new Node(elements[0]);
		Node current = head;
		for (int i =1; i < elements.length; i++ ) {
			current.next = new Node(elements[i]);
			current = current.next;
		}
		this.head = head;
	}
	
	/**
	 * 
	 * @post | getLength() == old(getLength())+1
	 * @post | 
	 * @mutates | this
	 * @post | intAt(old(getLength())) == a
	 *
	 */
	public void intAppend(int a) {
		if (head == null) {
			head = new Node(a);
		}
		Node na = new Node(a);
		Node tail = head;
		while (tail.next != null) {
			tail = tail.next;
		}
		tail.next = na;
		
	}
	/**
	 * @pre | getLength() > 0 
	 * @post | getLength() == old(getLength()) - 1
	 * @mutates | this
	 * 
	 */
	
	public void intDelete() {
		Node tail = head;
		for (int i =0; i < getLength()-1; i++) {
			tail = tail.next;
		}
		tail.next = null;
	
	}

}


