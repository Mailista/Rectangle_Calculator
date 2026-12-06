package ru.oivt.rectanglegui.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class RectangleTest {

	@Test
	void testPerimeter() {
		Rectangle rect = new Rectangle(3.0, 4.0);
		assertEquals(14.0, rect.perimeter(), 1e-9);
	}

	@Test
	void testArea() {
		Rectangle rect = new Rectangle(3.0, 4.0);
		assertEquals(12.0, rect.area(), 1e-9);
	}

	@Test
	void testDiagonal() {
		Rectangle rect = new Rectangle(3.0, 4.0);
		assertEquals(5.0, rect.diagonal(), 1e-9);
	}

	@Test
	void testInscribedCircleRadius() {
		Rectangle square = new Rectangle(5.0, 5.0);
		assertEquals(2.5, square.inscribedCircleRadius(), 1e-9);
		
		Rectangle rect = new Rectangle(3.0, 4.0);
		assertThrows(IllegalStateException.class, rect::inscribedCircleRadius);
	}

	@Test
	void testIsSquare() {
		Rectangle rect = new Rectangle(3.0, 4.0);
		Rectangle square = new Rectangle(5.0, 5.0);

		assertFalse(rect.isSquare());
		assertTrue(square.isSquare());
	}

}
