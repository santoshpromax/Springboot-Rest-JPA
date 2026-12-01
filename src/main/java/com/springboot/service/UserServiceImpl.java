package com.springboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.springboot.dto.UserDto;
import com.springboot.entity.User;
import com.springboot.exception.ResourceNotFoundException;
import com.springboot.mapper.UserMapper;
import com.springboot.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	
	private final UserRepository userRepository;
	private final UserMapper userMapper;
	
	public UserServiceImpl(UserRepository repository , UserMapper userMapper)
	{
		this.userRepository=repository;
		this.userMapper= userMapper;
	}
	
	
	@Override
	public UserDto createUser(UserDto userDto) {
		// TODO Auto-generated method stub
		User user =userMapper.toEntity(userDto);
		User savedUser =userRepository.save(user);
		return userMapper.todto(savedUser);
		
	}


	@Override
	public UserDto getUserById(Long id) {
		// TODO Auto-generated method stub
		User user= userRepository.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("User not found with id " + id));
		
		return userMapper.todto(user);
		/*
		 * @Override public UserDto getUserById(Long id) { // TODO Auto-generated method
		 * stub User user = userRepository.findById(id).orElseThrow(()->new
		 * ResourceNotFoundException("User not found with id " + id); return
		 * userMapper.todto(user); }
		 */
	}


	@Override
	public List<UserDto> getAllUsers() {
		// TODO Auto-generated method stub
		List<User> users=userRepository.findAll();
		return users.stream().map(userMapper::todto).toList();
		
	}


	@Override
	public UserDto updateUser(Long id, UserDto userdto) {
		// TODO Auto-generated method stub
		User user= userRepository.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("User not found with id " + id));
		
		user.setFirstName(userdto.getFirstName());
		user.setLastName(userdto.getLastName());
		user.setEmail(userdto.getEmail());
		User updatedUSer=userRepository.save(user);
		return userMapper.todto(updatedUSer);
	}


	@Override
	public void deleteUser(Long id) {
		// TODO Auto-generated method stub
		User user= userRepository.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("User not found with id " + id));
		//userRepository.deleteById(id);
		userRepository.delete(user);
		
	}


	

}
