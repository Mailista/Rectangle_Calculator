package ru.oivt.rectanglegui.util;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ValidationUtilsTest {

	@Test
	void testValidNumbers() {
		assertEquals(3.5, ValidationUtils.parsePositiveDouble("3.5", "a"), 1e-9);
		assertEquals(4.2, ValidationUtils.parsePositiveDouble(" 4.2", "b"), 1e-9);
	}
	
	@Test
	void testInvalidInputs() {
		assertThrows(IllegalArgumentException.class, () -> ValidationUtils.parsePositiveDouble("", "a"));
		assertThrows(IllegalArgumentException.class, () -> ValidationUtils.parsePositiveDouble("  ", "a"));
		assertThrows(IllegalArgumentException.class, () -> ValidationUtils.parsePositiveDouble("abc", "a"));
		assertThrows(IllegalArgumentException.class, () -> ValidationUtils.parsePositiveDouble("0", "b"));
		assertThrows(IllegalArgumentException.class, () -> ValidationUtils.parsePositiveDouble("-3.5", "b"));
		
	}
	
}
