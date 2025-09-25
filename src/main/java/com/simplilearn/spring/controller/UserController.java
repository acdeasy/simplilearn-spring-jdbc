package com.simplilearn.spring.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.simplilearn.spring.model.User;
import com.simplilearn.spring.service.UserService;

@Controller
public class UserController {

	UserService service;
	
	UserController(UserService service) {
		this.service = service;
	}
	
	@GetMapping("/")
	String showHome() {
		return "home";
	}
	

	@GetMapping("/list")
	String listUsers(Model model) {
		List<User> users = service.findAll();
		
		model.addAttribute("users", users);
		
		return "list";
	}

//	ALTERNATE WAY TO RETURN THE LIST
//	@GetMapping("/list")
//	ModelAndView listUsers() {
//	
//		List<User> users = service.findAll();
//		
//		return new ModelAndView("list", "users", users);
//	}
	
	
	// request the form
	@GetMapping("/add")
	String addUser(User user) { // no model needed to display an empty form. See add.html - user is an object that 
		return "add";			// will contain each of the values of the text boxes in the form in add.html
	}

	// send the form to the SQL db
	@PostMapping("/add")
	String saveUser(User user, BindingResult result) { // Binding Result passes errors to the form
		
		if (result.hasErrors()) {
			return "add";
		}
		
		// check if submitted username is a dupe
		Optional<User> existingUser = service.findByUsername(user);
		if (existingUser.isPresent()) {
			result.rejectValue("username", "error.user", "Username already exists. And you knew that.");
			return "add";
		}
		
		service.save(user);
		return "redirect:/list";
	}

	@GetMapping("/edit/{id}")
	ModelAndView editUser(@PathVariable int id) {
		
		Optional<User> user = service.findById(id);
		
		if (user.isPresent()) {
			return new ModelAndView("edit", "user", user.get());
		}
		else {
			return new ModelAndView("redirect:/list");
		}
	}
	
	// send the form to the SQL db to update the user
	@PostMapping("/edit/{id}")
	String updateUser(User user, BindingResult result) {
		
		// check if submitted username is a dupe
		Optional<User> existingUser = service.findByUsername(user);
		if (existingUser.isPresent()) {
			result.rejectValue("username", "error.user", "Username already exists. And you knew that.");
			return "edit";
		}
		
		service.update(user);
		return "redirect:/list";
	}
	
	@GetMapping("/delete/{id}")
	String deleteUser(@PathVariable int id) {
		
		service.delete(id);
		return "redirect:/list";
	}
}
