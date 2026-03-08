package com.justin.project.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.justin.project.model.User;
import com.justin.project.repository.UserRepository;

@Service
public class UserService
{
	private final UserRepository userRepository;
	
	public UserService(UserRepository userRepository)
	{
		this.userRepository = userRepository;
	}
	
	public User saveUser(User user)
	{
		return userRepository.save(user);
	}
	
	public Optional<User> getUserByEmail(String email)
	{
		return userRepository.findByEmail(email);
	}

}
