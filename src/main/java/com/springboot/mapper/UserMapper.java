package com.springboot.mapper;

import org.springframework.stereotype.Component;

import com.springboot.dto.UserDto;
import com.springboot.entity.User;

@Component
public class UserMapper {

	public UserDto todto(User user)
	{

		/*
		 * UserDto userDto= new UserDto(); userDto.setId(user.getId());
		 * userDto.setFirstName(user.getFirstName());
		 * userDto.setLastName(user.getLastName()); userDto.setEmail(user.getEmail());
		 * return userDto;
		 */
		
		return new UserDto(user.getId(),user.getFirstName(),user.getLastName(),user.getEmail());
		
	}
	public User toEntity(UserDto dto)
	{
		return new User(dto.getId(),dto.getFirstName(),dto.getLastName(),dto.getEmail());
		
	}
}
