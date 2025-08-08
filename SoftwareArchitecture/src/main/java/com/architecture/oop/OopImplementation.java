package com.architecture.oop;

import lombok.Getter;
import lombok.Setter;

/**
 * Contoh implementasi 4 pilar OOP dalam Java
 */
public class OopImplementation {

	// 1. Encapsulation - menggunakan Lombok untuk getter/setter
	@Getter
	@Setter
	public static class Animal {
		private String name;
		private int age;

		public Animal(String name, int age) {
			this.name = name;
			this.age = age;
		}
	}

	// 2. Abstraction - abstract class
	public abstract static class Shape {
		abstract double calculateArea();
	}

	// 3. Inheritance - class Circle mewarisi Shape
	public static class Circle extends Shape {
		private double radius;

		public Circle(double radius) {
			this.radius = radius;
		}

		@Override
		double calculateArea() {
			return Math.PI * radius * radius;
		}
	}

	// 4. Polymorphism - method overloading dan overriding
	public static class Calculator {
		// Method overloading (compile-time polymorphism)
		public int add(int a, int b) {
			return a + b;
		}

		public double add(double a, double b) {
			return a + b;
		}

		// Method overriding (runtime polymorphism)
		@Override
		public String toString() {
			return "Calculator instance";
		}
	}
}