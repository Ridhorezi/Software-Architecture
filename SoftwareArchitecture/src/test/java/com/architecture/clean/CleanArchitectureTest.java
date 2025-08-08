package com.architecture.clean;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CleanArchitectureTest {

	@Test
	void testCleanArchitectureLayers() {
		
		// Setup
		UserRepository repository = new UserImpl();
		UserService service = new UserService(repository);
		UserController controller = new UserController(service);

		// Test data
		String userId = "123";
		User user = new User(userId, "John Doe", "john@example.com");
		repository.saveUser(user);

		// Test
		User retrievedUser = controller.getUser(userId);
		assertEquals("john@example.com", retrievedUser.getEmail());

		controller.updateUserEmail(userId, "new@example.com");
		User updatedUser = controller.getUser(userId);
		assertEquals("new@example.com", updatedUser.getEmail());

		System.out.println("Clean architecture layers work correctly");
		System.out.println("Original email: john@example.com");
		System.out.println("Updated email: " + updatedUser.getEmail());
	}
}