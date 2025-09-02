package com.example.demo.user.service;

import java.util.List;

import com.example.demo.user.entity.User;
import com.example.demo.user.entity.UserDTO;

public interface UserService {
	
	User createUser(UserDTO user);
	User updateUser(int id,UserDTO user);
	List<User> getAllUserDetails();
	User getUserById(int id);
	void deleteUser(int id);
	//public void updateUserFirstName(int id,String firstName);
	 public void updateLastName(int id,String lastName);

}
