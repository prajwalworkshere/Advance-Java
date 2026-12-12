package com.cdac.tester;
import org.hibernate.*;
import com.cdac.utils.HibernateUtils;

public class TestHibernate {

	public static void main(String[] args) {
//		SessionFactory implements Autocloseable Interface So We Can USe It directly inside the try block and it will get closed automatically once came out of try block(Try Block With Resources)
//		HibernateUtils.getFactory() we are using bcoz it willl directly load the class and static method will get loaded and executed so session factory object will get build 
		try(SessionFactory sf=HibernateUtils.getFactory()){
				System.out.println("Hibernate Running");
		
		} //JVM --> sf.close () Automatically -> DBCP Cleaned Up --> DB Connections Are Closed
	    catch(Exception e) {
	    	e.printStackTrace();
	    }
	
	}
	

}
