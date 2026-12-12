package com.cdac.utils;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.hibernate.SessionFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class TestHibernateUtils {
	private static SessionFactory sf;

	@BeforeAll
	//to declare a static method which called only once before any of the test case is called
	static void setUpBeforeClass() throws Exception {
		//get sf= object
		sf=HibernateUtils.getFactory();
	
	}

	@AfterAll
// After all of the test cases are called 
	static void tearDownAfterClass() throws Exception {
		sf.close(); //DBCP Will be closed
	}

	@Test
//	 To declare the test Case
	void testHibernateBooting() {
//	 Checking sf object is not null
		assertNotNull(sf);
	}

}
