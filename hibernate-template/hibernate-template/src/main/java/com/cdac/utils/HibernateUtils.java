package com.cdac.utils;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

//@SuppressWarnings("unused")
public class HibernateUtils {
		private static SessionFactory factory; //Creates a SF Reference
		static {
			System.out.println("Inside the Static Block");
	//		Building the SessionFactory From Builder Configuration class
			
			 factory= new Configuration() 									// Creates a Empty configuration object 
													     .configure() 					// loads properties from hibernate configuration files => hibernate.cfg.xml   
													     .buildSessionFactory(); // build session factory 
		}
		
		public static SessionFactory getFactory() {
			return factory;
	}
	
	
	
}
