package intlist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class IntListTest {

	@Test
	void test() {
		int[] myIntegers = {1, 3, 7, 8};
		IntList myIntList = new IntList(myIntegers);
		assertEquals(4, myIntList.getLength());
		myIntList.intAppend(9);
		assertEquals(5, myIntList.getLength());
		myIntList.intDelete();
		assertEquals(4, myIntList.getLength());
		// Test op representation exposure 
		myIntegers[0] = 0;
		myIntegers[1] = 2;
		assertArrayEquals(new int[] {1, 3, 7, 8}, myIntList.getElements());
		assertEquals(1, myIntList.intAt(0));
		assertArrayEquals(new int[] {0, 2, 7, 8}, myIntegers);
		
		//int[] myInt = {};
		//IntList myShortList = new IntList(myInt);
		//myShortList.intDelete();
		assertThrows(IllegalArgumentException.class, () -> new IntList(null));
		
		// Test op representation exposure 
		int[] els = myIntList.getElements();
		els[0] = 39;
		els[1] = 100;
		assertArrayEquals(new int[] {1,3,7,8}, myIntList.getElements());
		//assertEquals(999, 1); 
		
		
	}

}
