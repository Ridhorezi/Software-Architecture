package com.architecture.solid;

import java.util.List;

/**
 * Implementasi SOLID principles dalam Java
 */
public class SolidPrinciples {

	// 1. Single Responsibility Principle
	public static class UserService {
		public void registerUser(String username) {
			// Hanya bertanggung jawab untuk registrasi user
			System.out.println("Registering user: " + username);
		}
	}

	public static class EmailService {
		public void sendEmail(String to, String message) {
			// Hanya bertanggung jawab mengirim email
			System.out.println("Sending email to: " + to + ", message: " + message);
		}
	}

	// 2. Open/Closed Principle
	public interface Shape {
		double calculateArea();
	}

	public static class Rectangle implements Shape {
		private double width;
		private double height;

		public Rectangle(double width, double height) {
			this.width = width;
			this.height = height;
		}

		@Override
		public double calculateArea() {
			return width * height;
		}
	}

	public static class AreaCalculator {
		public double calculateTotalArea(List<Shape> shapes) {
			return shapes.stream().mapToDouble(Shape::calculateArea).sum();
		}
	}

	// 3. Liskov Substitution Principle
	public static class Bird {
		public void eat() {
			System.out.println("Bird is eating");
		}
	}

	public static class FlyingBird extends Bird {
		public void fly() {
			System.out.println("Bird is flying");
		}
	}

	// 4. Interface Segregation Principle
	public interface Worker {
		void work();
	}

	public interface Eater {
		void eat();
	}

	public static class HumanWorker implements Worker, Eater {
		@Override
		public void work() {
			System.out.println("Human working");
		}

		@Override
		public void eat() {
			System.out.println("Human eating");
		}
	}

	// 5. Dependency Inversion Principle
	public interface Database {
		void save(String data);
	}

	public static class MySQLDatabase implements Database {
		@Override
		public void save(String data) {
			System.out.println("Saving to MySQL: " + data);
		}
	}

	public static class DataManager {
		private final Database database;

		public DataManager(Database database) {
			this.database = database;
		}

		public void saveData(String data) {
			database.save(data);
		}
	}
}