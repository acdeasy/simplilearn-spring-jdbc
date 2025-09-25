package com.simplilearn.spring.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.simplilearn.spring.model.User;
import com.simplilearn.spring.repository.UserRepository;

@Service
public class UserService {
	

	UserRepository repository;
	
	UserService(UserRepository repository) { // this is constructor injection - no @autowired
		this.repository = repository;
	}
	
	public List<User> findAll() {
		
		// normally you'd have business logic here
		
		return repository.findAll();
	}

	public void save(User user) {
		
		repository.save(user);
	}

	public Optional<User> findByUsername(User user) {
		return repository.findByUsername(user);
	}
	
	public Optional<User> findById(int id) {
		return repository.findById(id);
	}
	
	private void validate(User user) {
		if (user.getUsername() == null || user.getUsername().isEmpty() ||
			user.getFirstName() == null || user.getFirstName().isEmpty() ||
			user.getLastName() == null || user.getLastName().isEmpty()) {
			throw new IllegalArgumentException("Invalid user data");
		}

	}

	public void update(User user) {
		validate(user);
		repository.update(user);
	}


	public void delete(int id) {
		repository.delete(id);
	}

}
