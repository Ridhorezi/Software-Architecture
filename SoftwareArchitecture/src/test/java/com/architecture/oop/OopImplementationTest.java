package com.architecture.oop;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OopImplementationTest {

	@Test
	void testEncapsulation() {
		OopImplementation.Animal animal = new OopImplementation.Animal("Dog", 5);
		assertEquals("Dog", animal.getName());
		assertEquals(5, animal.getAge());
		animal.setAge(6);
		assertEquals(6, animal.getAge());
		System.out.println("Encapsulation test passed - Animal: " + animal.getName() + ", Age: " + animal.getAge());
	}

	@Test
	void testInheritanceAndAbstraction() {
		OopImplementation.Circle circle = new OopImplementation.Circle(5.0);
		assertEquals(78.53981633974483, circle.calculateArea(), 0.0001);
		System.out.println("Circle area: " + circle.calculateArea());
	}

	@Test
	void testPolymorphism() {
		OopImplementation.Calculator calc = new OopImplementation.Calculator();
		// Method overloading
		assertEquals(5, calc.add(2, 3));
		assertEquals(5.5, calc.add(2.2, 3.3), 0.0001);
		// Method overriding
		assertEquals("Calculator instance", calc.toString());
		System.out.println(
				"Polymorphism test passed - add int: " + calc.add(2, 3) + ", add double: " + calc.add(2.2, 3.3));
	}
}