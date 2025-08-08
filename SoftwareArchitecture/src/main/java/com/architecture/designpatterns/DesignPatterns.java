package com.architecture.designpatterns;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi berbagai design pattern dalam Java
 */
public class DesignPatterns {

	// 1. Factory Pattern
	public interface Animal {
		void speak();
	}

	public static class Dog implements Animal {
		@Override
		public void speak() {
			System.out.println("Woof!");
		}
	}

	public static class Cat implements Animal {
		@Override
		public void speak() {
			System.out.println("Meow!");
		}
	}

	public static class AnimalFactory {
		public Animal createAnimal(String type) {
			return switch (type.toLowerCase()) {
				case "dog" -> new Dog();
				case "cat" -> new Cat();
				default -> throw new IllegalArgumentException("Unknown animal type");
			};
		}
	}

	// 2. Builder Pattern
	public static class Computer {
		private String CPU;
		private String RAM;
		private String storage;

		private Computer(Builder builder) {
			this.CPU = builder.CPU;
			this.RAM = builder.RAM;
			this.storage = builder.storage;
		}

		public static class Builder {
			private String CPU;
			private String RAM;
			private String storage;

			public Builder setCPU(String CPU) {
				this.CPU = CPU;
				return this;
			}

			public Builder setRAM(String RAM) {
				this.RAM = RAM;
				return this;
			}

			public Builder setStorage(String storage) {
				this.storage = storage;
				return this;
			}

			public Computer build() {
				return new Computer(this);
			}
		}

		@Override
		public String toString() {
			return "Computer [CPU=" + CPU + ", RAM=" + RAM + ", storage=" + storage + "]";
		}
	}

	// 3. Singleton Pattern
	public static class DatabaseConnection {
		private static DatabaseConnection instance;

		private DatabaseConnection() {
			// Private constructor
		}

		public static synchronized DatabaseConnection getInstance() {
			if (instance == null) {
				instance = new DatabaseConnection();
			}
			return instance;
		}

		public void connect() {
			System.out.println("Connected to database");
		}
	}

	// 4. Observer Pattern
	public static class NewsAgency {
		private String news;
		private List<Channel> channels = new ArrayList<>();

		public void addObserver(Channel channel) {
			channels.add(channel);
		}

		public void removeObserver(Channel channel) {
			channels.remove(channel);
		}

		public void setNews(String news) {
			this.news = news;
			notifyObservers();
		}

		private void notifyObservers() {
			channels.forEach(channel -> channel.update(news));
		}
	}

	public interface Channel {
		void update(String news);
	}

	public static class NewsChannel implements Channel {
		private String news;

		@Override
		public void update(String news) {
			this.news = news;
			System.out.println("News updated: " + news);
		}
	}

	// 5. Strategy Pattern
	public interface PaymentStrategy {
		void pay(int amount);
	}

	public static class CreditCardPayment implements PaymentStrategy {
		@Override
		public void pay(int amount) {
			System.out.println("Paying " + amount + " using Credit Card");
		}
	}

	public static class PayPalPayment implements PaymentStrategy {
		@Override
		public void pay(int amount) {
			System.out.println("Paying " + amount + " using PayPal");
		}
	}

	public static class ShoppingCart {
		private PaymentStrategy paymentStrategy;

		public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
			this.paymentStrategy = paymentStrategy;
		}

		public void checkout(int amount) {
			paymentStrategy.pay(amount);
		}
	}

	// 6. Adapter Pattern
	public static class LegacySystem {
		public void specificRequest() {
			System.out.println("Legacy system request");
		}
	}

	public interface TargetSystem {
		void request();
	}

	public static class Adapter implements TargetSystem {
		private LegacySystem legacySystem;

		public Adapter(LegacySystem legacySystem) {
			this.legacySystem = legacySystem;
		}

		@Override
		public void request() {
			legacySystem.specificRequest();
		}
	}
}