package com.example.demo.user.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.example.demo.user.entity.User;
import com.example.demo.user.entity.UserDTO;
import com.example.demo.user.exception.UserNotFoundException;
import com.example.demo.user.repo.UserCustomRepository;
import com.example.demo.user.repo.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private UserCustomRepository customrepo;

	public User createUser(UserDTO user) {
		try {
			if (user.getFirstName() != null && user.getLastName() != null) {
				User u1 = new User();
				u1.setFirstName(user.getFirstName());
				u1.setLastName(user.getLastName());
				u1.setEmailAddress(user.getEmailAddress());
				return userRepo.save(u1);
			}

		} catch (DataIntegrityViolationException e) {
			System.out.println(e.getMessage());

			
		}
		return null;
	}
   @Transactional
	public User updateUser(int id, UserDTO user) {
		User u1 = userRepo.findById((long) id).orElseGet(null);
		u1.setFirstName(user.getFirstName());
		u1.setLastName(user.getLastName());
		u1.setEmailAddress(user.getEmailAddress());
		return u1;
	}
	
	

	public List<User> getAllUserDetails() {
		return userRepo.findAll();
	}

	public User getUserById(int id) {
//		try {
			return userRepo.findById((long) id)
					.orElseThrow(() -> new UserNotFoundException("User with Id" + id + "not found"));
		//  } catch (Exception e) {
			//throw new UserServiceException("error occur while retriving user" + id, e);
		 }
	   //}

	public void deleteUser(int id) {
		userRepo.deleteById((long) id);

	}
     
//	@Transactional
//	public void updateUserFirstName(int id, String firstName) {
//		int rowsUpdated= userRepo.updateFirstName(id, firstName);
//		 if(rowsUpdated==0) {
//			 throw new RuntimeException("emp id not fount"+id);
//		 }
//	}
		 
		 public void updateLastName(int id,String lastName) {
			 customrepo.updateLastName(id, lastName);
			 
		 
		 
		 
		
		
	}

}
