package intlist;

/**
 * Elke instantie van deze klasse slaat een reeks int-waarden op. 
 */
public class IntList {
	
	
	/**
	 * 
	 * 
	 * @representationObject
	 */

	private class Node {
		int value;
		Node next;
		
		Node (int valuex) {
			value = valuex;
			next = null;
		}
		
	
	}

	private Node head;
	/**
	 * 
	 * @post | result == getElements().length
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
			node = node.next;
		}
		return counter;
	}
	/**
	 * @pre | 0 <= ind && getLength() > ind
	 * @post | result == getElements()[ind]
	 * 
	 */
	
	public int intAt(int ind) {
		Node node = head;
		for (int i =0; i<ind; i++) {
			node = node.next;
		}
		return node.value; // moet ik hiervan een clone teruggeven? Nee!
		//Een int is een zogenaamd 'primitief type'. 
		//Primitieve types worden in Java altijd als een kopie (pass-by-value) doorgegeven. 
		//Alleen bij objecten en arrays (die via referenties/geheugenadressen werken) moet je clone() gebruiken. 
	}
	
	/**
	 * @post | result != null
	 * @creates | result
	 * @post | result.length == getLength()
	 */
	public int[] getElements() {
		int[] result = new int[getLength()];
		Node node = head;
		for (int i=0; i<getLength(); i++) {
			result[i] = node.value;
			node = node.next;
		}
		return result;
	}
	
	/**
	 * @post | getLengte
	 * @param elements
	 */
	
	public IntList (int[] elements) {
		if (elements == null) {
			throw new IllegalArgumentException();
		}
		//if(IntStream.range(0, elements.length).anyMatch(i-> elements[i] == null)) {
			//throw new IllegalArgumentException();
		//}
		
		if (elements.length == 0) { // 
	        this.head = null;
	        return;
	    }
		Node head = new Node(elements[0]);
		Node current = head;
		for (int i =1; i < elements.length; i++ ) {
			current.next = new Node(elements[i]);
			current = current.next;
		}
		this.head = head;
	}
	
	/**
	 * @mutates | this
	 * @post | getLength() == old(getLength())+1
	 * @post | Arrays.equals(getElements(), 0, old(getLength()), old(getElements()), 0, old(getLength()))
	 * @post | intAt(old(getLength())) == a
	 * 
	 *
	 */
	public void intAppend(int a) {
		if (head == null) {
			head = new Node(a);
			return;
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
	 * @mutates | this
	 * @post | getLength() == old(getLength()) - 1
	 * @post | Arrays.equals(getElements(), 0, getLength(), old(getElements()), 0, getLength())
	 * 
	 */
	
	public void intDelete() {
		if (head.next == null) {
			head = null;
			return;
		}
		Node tail = head;
		for (int i =0; i < getLength()-2; i++) {
			tail = tail.next;
		}
		tail.next = null;
	
	}

}


