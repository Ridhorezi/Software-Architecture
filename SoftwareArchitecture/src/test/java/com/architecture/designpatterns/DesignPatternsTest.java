package com.architecture.designpatterns;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DesignPatternsTest {

	@Test
	void testFactoryPattern() {
		DesignPatterns.AnimalFactory factory = new DesignPatterns.AnimalFactory();
		DesignPatterns.Animal dog = factory.createAnimal("dog");
		dog.speak();
		DesignPatterns.Animal cat = factory.createAnimal("cat");
		cat.speak();
		System.out.println("Factory pattern creates objects without exposing instantiation logic");
	}

	@Test
	void testBuilderPattern() {
		DesignPatterns.Computer computer = new DesignPatterns.Computer.Builder().setCPU("Intel i7").setRAM("16GB")
				.setStorage("512GB SSD").build();
		System.out.println("Built computer: " + computer);
		assertNotNull(computer);
	}

	@Test
	void testSingletonPattern() {
		DesignPatterns.DatabaseConnection instance1 = DesignPatterns.DatabaseConnection.getInstance();
		DesignPatterns.DatabaseConnection instance2 = DesignPatterns.DatabaseConnection.getInstance();
		assertSame(instance1, instance2);
		System.out.println("Singleton ensures only one instance exists");
	}

	@Test
	void testObserverPattern() {
		DesignPatterns.NewsAgency agency = new DesignPatterns.NewsAgency();
		DesignPatterns.NewsChannel channel = new DesignPatterns.NewsChannel();
		agency.addObserver(channel);
		agency.setNews("Breaking news!");
		System.out.println("Observer pattern notifies all subscribers on change");
	}

	@Test
	void testStrategyPattern() {
		DesignPatterns.ShoppingCart cart = new DesignPatterns.ShoppingCart();
		cart.setPaymentStrategy(new DesignPatterns.CreditCardPayment());
		cart.checkout(100);
		cart.setPaymentStrategy(new DesignPatterns.PayPalPayment());
		cart.checkout(200);
		System.out.println("Strategy pattern allows changing algorithms at runtime");
	}

	@Test
	void testAdapterPattern() {
		DesignPatterns.LegacySystem legacy = new DesignPatterns.LegacySystem();
		DesignPatterns.TargetSystem adapter = new DesignPatterns.Adapter(legacy);
		adapter.request();
		System.out.println("Adapter pattern bridges incompatible interfaces");
	}
}