package junitLearning.calculation;

import static org.junit.Assert.*;

import org.junit.Test;

public class ArraysProblemTest {

	@Test
	public void test() {

		ArraysProblem pro = new ArraysProblem();
		
		
		assertThrows(NullPointerException.class,()-> pro.arraysCheck(null));

	}

}
