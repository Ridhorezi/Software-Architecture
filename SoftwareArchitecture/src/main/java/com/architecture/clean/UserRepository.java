package com.architecture.clean;

public interface UserRepository {
	
	User getUserById(String id);

	void saveUser(User user);
}
