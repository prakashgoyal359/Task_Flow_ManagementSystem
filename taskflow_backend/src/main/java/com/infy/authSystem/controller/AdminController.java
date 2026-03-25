package com.infy.authSystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.infy.authSystem.entity.User;
import com.infy.authSystem.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class AdminController {

	private final UserRepository userRepo;

	public AdminController(UserRepository userRepo) {
		this.userRepo = userRepo;
	}

	// GET ALL USERS
	@GetMapping("/users")
	public List<User> getAllUsers() {
		return userRepo.findAll();
	}

	// CHANGE USER ROLE
	@PatchMapping("/users/{id}/role")
	public User updateRole(@PathVariable Long id, @RequestBody User updatedUser) {

		User user = userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

		user.setRole(updatedUser.getRole());

		return userRepo.save(user);
	}

	// ACTIVATE / DEACTIVATE USER
	@PatchMapping("/users/{id}/status")
	public User updateStatus(@PathVariable Long id, @RequestBody User updatedUser) {

		User user = userRepo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
		if (user.isActive()) {
			user.setActive(false);
		} else {
			user.setActive(true);
		}

		return userRepo.save(user);
	}

	// DELETE USER
	@DeleteMapping("/users/{id}")
	public void deleteUser(@PathVariable Long id) {

		userRepo.deleteById(id);
	}

}