package com.architecture.clean;

public class UserService {

	private final UserRepository userRepository;

	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public User getUser(String id) {
		return userRepository.getUserById(id);
	}

	public void updateUserEmail(String id, String newEmail) {
		User user = userRepository.getUserById(id);
		user.setEmail(newEmail);
		userRepository.saveUser(user);
	}
}