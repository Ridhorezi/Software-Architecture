package com.architecture.clean;

public class UserImpl implements UserRepository {

	private final java.util.Map<String, User> users = new java.util.HashMap<>();

	@Override
	public User getUserById(String id) {
		return users.get(id);
	}

	@Override
	public void saveUser(User user) {
		users.put(user.getId(), user);
	}
}