package com.junitin.stepes.junitin.stepes;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ApplicationTests {

	private MyMath math = new MyMath();
	List<String> todos = Arrays.asList("AWS","Azure","DevOps");

	@Test
	void contextLoads() {

		int[] numbers = {1,2,3};
		int result = math.calculateSum(numbers);
		System.out.println(result);
		int expectedResult = 6;
		assertEquals(result,expectedResult);
	}

	@Test
	void test() {

		int[] numbers = {1,2,3};
		int result = math.calculateSum(numbers);
		System.out.println(result);
		int expectedResult = 6;
		assertEquals(result,expectedResult);
	}

	@Test
	void test1(){

		boolean test = todos.contains("AWS");
		boolean test2 =todos.contains("GP");
		assertEquals(true, test);
		assertEquals(3,todos.size());
		assertTrue(test);
		assertFalse(test2);
		assertArrayEquals(new int[] {1,2},new int[] {1,2});

	}

}
