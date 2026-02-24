package intlist;

import java.util.stream.IntStream;

/**
 * Elke instantie van deze klasse slaat een reeks int-waarden op. 
 */
public class IntList {
	/**
	 * @invar | elements != null

	 * 
	 * @representationObject
	 */
	private int[] elements;


	
	public int getLength() {
		return elements.length;
	}
	/**
	 * @pre | i >= 0 && i < getLength() 
	 * 
	 */
	
	public int intAt(int i) {
		return elements[i];
	}
	
	/**
	 * 
	 * @post | result != null
	 * @post | result.length == getLength()
	 */
	public int[] getElements() {
		return elements.clone();
	}
	public IntList (int[] elements) {
		if (elements == null) {
			throw new IllegalArgumentException();
		}
		//if(IntStream.range(0, elements.length).anyMatch(i-> elements[i] == null)) {
			//throw new IllegalArgumentException();
		//}
		
		this.elements = elements.clone();
	}
	
	/**
	 * 
	 * @post | getLength() == old(getLength())+1
	 * @post | IntStream.range(0, old(getLength())).allMatch(i -> elements[i] == old(elements[i]));
	 * @mutates | this
	 * @post | intAt(old(getLength())) == a
	 *
	 */
	public void intAppend(int a) {
		int n = this.getLength();
		int[] result = new int[n+1];
		for (int i=0; i < n; i++) {
			result[i] = elements[i];
		}
		result[n] = a;
		elements = result;
	}
	/**
	 * @pre | getLength() > 0 
	 * @post | getLength() == old(getLength()) - 1
	 * @mutates | this
	 * @post | IntStream.range(0, old(getLength())-1).allMatch(i -> elements[i] == old(elements[i]));
	 * 
	 */
	
	public void intDelete() {
		int[] result = new int[getLength()-1];
		for (int i=0; i < getLength()-1; i++) {
			result[i] = elements[i];
		}
		elements = result;
	}

}


