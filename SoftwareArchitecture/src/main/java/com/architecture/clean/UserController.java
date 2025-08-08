package com.architecture.clean;

public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	public User getUser(String id) {
		return userService.getUser(id);
	}

	public void updateUserEmail(String id, String newEmail) {
		userService.updateUserEmail(id, newEmail);
	}
}