package com.springboot.service;

import java.util.List;

import com.springboot.dto.UserDto;

public interface UserService {
	
	public UserDto createUser(UserDto userDto);
	
	 public UserDto getUserById(Long id);
	 List<UserDto> getAllUsers();

	 UserDto updateUser(Long id, UserDto userdto);
	 void deleteUser(Long id);
}

