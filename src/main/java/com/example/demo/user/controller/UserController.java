package com.example.demo.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.user.entity.User;
import com.example.demo.user.entity.UserDTO;
import com.example.demo.user.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	 private UserService userService;
	
	
	@PostMapping("/save")
	public ResponseEntity<User> createUser(@RequestBody @Valid UserDTO userDto){
	
//	try {
		User createUser=userService.createUser(userDto);
		return new ResponseEntity<User>(createUser,HttpStatus.CREATED );
	//}
//	catch(Exception e) {
//		System.out.println(e.getLocalizedMessage());
//		throw e;
//		
	//}
	//return null;
	}
	
	@GetMapping("/allUser")
	public ResponseEntity<List<User>> getAllUsers(){
		List<User> allUsers=userService.getAllUserDetails();
		return new ResponseEntity<>(allUsers,HttpStatus.OK);
	}
	
	@GetMapping("/findById/{id}")
	public ResponseEntity<User> getUserById(@PathVariable("id")  int id){
		User user=userService.getUserById(id);
		return new ResponseEntity<>(user,HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<User> updateUser(@PathVariable("id") int id,@RequestBody UserDTO userDto){
	 User updatedUser=userService.updateUser(id, userDto);
		return new ResponseEntity<>(updatedUser,HttpStatus.OK);
		
	}
	
//	@PutMapping("/updateFirstName/{id}")
//	public ResponseEntity<String> updateUserFirstName(@PathVariable("id") int id,@RequestParam("firstName") String firstName){
//		userService.updateUserFirstName(id, firstName);
//		return ResponseEntity.ok("user first name is updated ");
//		
//		
//	}
	
	 
	@PutMapping("/lastName/{id}")
	public ResponseEntity<String> updateLastName(@PathVariable("id") int id,@RequestParam("lastName") String lastName){
		userService.updateLastName(id, lastName);
		return ResponseEntity.ok("last name updated");
		
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteUser(@PathVariable int id){
		userService.deleteUser(id);
		return new ResponseEntity<>(" id deleted",HttpStatus.OK);
		
	}
	
	
	
	

}
