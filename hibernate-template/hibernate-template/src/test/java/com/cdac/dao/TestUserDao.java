package com.cdac.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.SessionFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.cdac.dtos.UserDTO;
import com.cdac.entities.User;
import com.cdac.entities.UserRole;
import com.cdac.utils.HibernateUtils;

class TestUserDao {
	private static SessionFactory sf;
	private UserDao dao;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		sf = HibernateUtils.getFactory();
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
		sf.close();
	}

	@BeforeEach
	void setUp() throws Exception {
		dao = new UserDaoImpl();
	}

	void testUserSignUp() {
		//create new user object
		User user;//user - Does not exist
		user=new User("Rama Patil", "rama@gmail.com", "ram#123", LocalDate.parse("1993-10-20"), "9812345678",UserRole.ROLE_CANDIDATE,500);//user- transient
		String mesg = dao.userSignUp(user);
		System.out.println(mesg);
		//1st - expected result , 2nd - actual
		assertEquals(true, mesg.contains("successfully"));
	}
	@Test
	void testGetUserDetailsById() {
		User user = dao.getUserDetailsById(1l);
		System.out.println(user);
		if (user != null) {
			// 1st - expected result , 2nd - actual
			assertEquals(500, user.getRegAmount());
		}
	}
	@Test
	void testGetAllUsers() {
		List<User> users = dao.getAllUsers();
		users.forEach(System.out::println);
		assertEquals(7, users.size());
	}
	@Test
	void testSignIn() {
		User user=dao.signIn("rohan.kulkarni@gmail.com", "rohan@123");
		System.out.println(user);
		assertEquals(4l, user.getUserId());
	}
	@Test
	void testDeleteUser() {
		String mesg=dao.deleteUserByEmail("rohan.kulkarni@gmail.com");
		System.out.println(mesg);
		assertEquals(true, mesg.contains("deleted"));
	}
	@Test
	void testGetSelectedUserDetails() {
		List<UserDTO> list = dao.getSelectedUserDetails(UserRole.ROLE_CANDIDATE);
		list.forEach(System.out::println);
		assertEquals(3, list.size());
	}
	@Test
	void testApplyDiscountInRegAmount() {
		String mesg= dao.applyDiscountInRegAmount(UserRole.ROLE_COMPANY,100);
		
		assertEquals(true,mesg.contains("2"));
	}

}
