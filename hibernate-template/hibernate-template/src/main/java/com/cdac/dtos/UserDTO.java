package com.cdac.dtos;
//Get user id , full name , phone , reg amount for all the users under specific role
public record UserDTO(Long userId,String fullName,String phone,int regAmount) {

}
