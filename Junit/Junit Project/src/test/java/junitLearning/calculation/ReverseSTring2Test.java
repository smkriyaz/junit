package junitLearning.calculation;

import static org.junit.Assert.*;

import org.junit.Test;

public class ReverseSTring2Test {

	@Test
	public void test() {
		ReverseString2 obj = new ReverseString2();
		assertEquals("kms", obj.stringreverse("smk"));
	}
	
	@Test
	public void testcalc() {
		Calc cal = new Calc();
		assertEquals(10, cal.multiply(2, 5));
		
	}

}
