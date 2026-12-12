package com.cdac.dao;

import java.util.List;

import com.cdac.dtos.UserDTO;
import com.cdac.entities.User;
import com.cdac.entities.UserRole;

public interface UserDao {
//add a method for new user signup
	String userSignUp(User newUser);
	//add a method to get user details by user id
	User getUserDetailsById(Long userId);
	//get all user's details
	List<User> getAllUsers();
	//sign in
	User signIn(String email,String password);
	//delete user details
	String deleteUserByEmail(String email);
	/*
	 * Get user id , full name , phone , reg amount for all the users under specific role
	 */
	List<UserDTO> getSelectedUserDetails(UserRole role);
	/*
	 * Reduce the reg amount of all users from specific role
I/p - role discount
	 */
	String applyDiscountInRegAmount(UserRole role,int discount);
}