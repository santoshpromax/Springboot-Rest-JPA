package com.springboot.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.dto.UserDto;
import com.springboot.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	private final UserService userService;

	public UserController(UserService service) {
		
		this.userService = service;
	}
	
	@PostMapping
	public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto)
	{
		UserDto savedUser= userService.createUser(userDto);
		
		//return ResponseEntity.ok(savedUser);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
		
	}
	// Get user by id 
	@GetMapping("/{id}")
	public ResponseEntity<UserDto> getUserById(@PathVariable("id") Long  id)
	{
		UserDto userDto =userService.getUserById(id);
		return ResponseEntity.ok(userDto);
	}
	
	//build Get all user list 
	@GetMapping
	public ResponseEntity<List<UserDto>> getAllUsers()
	{
		List<UserDto> users= userService.getAllUsers();
		return ResponseEntity.ok(users);
	}
	
	//build update user method 
	@PutMapping("{id}")
	public ResponseEntity<UserDto> updateUser(@PathVariable Long  id, @RequestBody UserDto userDto)
	
	{
		System.out.println("updated name should be " + userDto.getFirstName());
		UserDto updatedUser = userService.updateUser(id, userDto);
		return ResponseEntity.ok(updatedUser);
		
	}
	
	//delete user by id
	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteUser(@PathVariable Long id)
	{
		userService.deleteUser(id);
		return ResponseEntity.ok("user Deleted sucessfully with id " +id);
	}
	

}
