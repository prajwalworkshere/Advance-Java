package com.cdac.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.*;

import com.cdac.dtos.UserDTO;
import com.cdac.entities.User;
import com.cdac.entities.UserRole;
import com.cdac.utils.HibernateUtils;

public class UserDaoImpl implements UserDao {

	@Override
	public String userSignUp(User newUser) {
		String message = "User registration failed ";
		// 1. Get Hibernate Session from SessionFactory
		/*
		 * API of SessionFactory(i/f) 1. Session openSession() throws HibernateException
		 * - Hibernate will create a NEW session(db cn , L1 cache) object per every call
		 * - Such Session object has to be closed explicitly(finally |
		 * try-with-resources OR 2. Session getCurrentSession() throws
		 * HibernateException - Hibernate creates a NEW session(db cn , L1 cache) object
		 * if there is no existing session object bound to current thread, otherwise
		 * returns the existing session - Such Session object is closed implicitly ,
		 * when the transaction is over(commit | rollback)
		 * 
		 * 
		 */
		Session session = HibernateUtils.getFactory().getCurrentSession();
		Session session2 = HibernateUtils.getFactory().getCurrentSession();
		System.out.println(session == session2);// t
		// 2. Begin Hibernate Transaction
		/*
		 * Session API 
		 * Transaction beginTransaction() throws HibernateException
		 * 
		 */
		Transaction tx = session.beginTransaction();
		try {
			/*
			 * Session API for saving info. void persist(Object transientEntity) throws
			 * HibernateException - persists given transient(not yet persistent) entity
			 * (insert query)
			 */
			System.out.println("before persist " + newUser.getUserId());// null
			// newUser - transient
			session.persist(newUser);// newUser - PERSISTENT (exists in L1 , doesn't exists in DB)
			tx.commit();// DML - insert
			message = "User registered successfully - " + newUser.getUserId();// generated auto inc id
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			// re throw the same exception to the caller- so that caller will know about the
			// error
			throw e;
		}
		// newUser - DETACHED (not a part of L1 , exists in DB)
		return message;
	}

	@Override
	public User getUserDetailsById(Long userId) {
		User user = null;
		// 1. Get Session from SessionFactory
		Session session = HibernateUtils.getFactory().getCurrentSession();
		// 2. Begin a Tx
		Transaction tx = session.beginTransaction();
		try {
			/*
			 * Session API to get entity by its id T find(Class<T> entityClass,Object
			 * entityId) throws HibernateException T - type of entity In case of valid ID ->
			 * returns PERSISTENT entity In case of invalid ID -> returns null
			 */
			user = session.find(User.class, userId);// select -> l1 cache
			user = session.find(User.class, userId);// from L1
			user = session.find(User.class, userId);// from L1
			user = session.find(User.class, userId);// from L1
			// user - PERSISTENT

			tx.commit();
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			// re throw the exception to the caller
			throw e;
		}
		return user;// user - DETACHED
	}

	@Override
	public List<User> getAllUsers() {
		List<User> users = null;
		String jpql = "select u from User u";
		// 1. Get Session from SessionFactory
		Session session = HibernateUtils.getFactory().getCurrentSession();
		// 2. Begin a Tx
		Transaction tx = session.beginTransaction();
		try {

			/*
			 * 1. SQL vs JPQL table - Entity class name column - Entity field names ? - ? |
			 * named IN parameters SQL - select * from users u JPQL - select u from User u |
			 * from User u- alias to entity u.* => all the fields 2. Create Hibernate Query
			 * Object , from Session Session API Query<T> createQuery(String jpql,Class<T>
			 * resultClass) 3. Execute the Query List<T> getResultList() - returns List of
			 * persistent entities , loaded from DB
			 * 
			 */
			users = session.createQuery(jpql, User.class) // Query<User>
					.getResultList();
			tx.commit();
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			// re throw the exception to the caller
			throw e;
		}
		return users;
	}

	@Override
	public User signIn(String email1, String password1) {
		User user=null;
		// 1. Get Session from SessionFactory
		String jpql="select u from User u where u.email=:em and u.password=:pass"; // :em is named parameter
		Session session = HibernateUtils.getFactory().getCurrentSession();
		// 2. Begin a Tx
		Transaction tx = session.beginTransaction();
		try {
/*
 * To set named IN parameter , method of Query interface
 * - public Query<T> setParameter(String paramName,Object value)
 * To get single result , Query API
 * public T getSingleResult() 
 * T - entity type
 * Executes select query & returns the T in case of success
 * In case of no results -> throws NoResultException
 * In case of multiple results -> throws NonUniqueResultException
 * In case of DML -> throws IllegalStateException
 * 
 * public T uniqueResult() 
 * In case of no results ->  returns null.
 * In case of multiple results -> throws NonUniqueResultException
 * In case of DML -> throws IllegalStateException
 *
 * 
 */
			user=session.createQuery(jpql, User.class) //Query
					.setParameter("em",email1)//Query
					.setParameter("pass",password1)//Query
					.getSingleResult();  // Here will get result / Select Query Will Fire 
			//=>valid login , user - PERSISTENT (exists in L1 , exists in DB)
			user.setPassword("123456");// Here Users password will change to 123456
			tx.commit();
			/*  after commit--> 
			 * 1. session.flush -> auto dirty checking -> existing entity state update
			 * -> DML - update (upon commit)
			 * 2. session.close()
			 */
		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			// re throw the exception to the caller
			throw e;
		}
		user.setPassword("8888888");//no update -> As Already committed --> DETACHED
		return user;//user - DETACHED
	}

	@Override
	public String deleteUserByEmail(String email1) {
		String mesg="user deletion failed";
		User user=null;
		String jpql="select u from User u where u.email=:em";
		// 1. Get Session from SessionFactory
		Session session=HibernateUtils.getFactory().getCurrentSession();
		//2. Begin a Tx
		Transaction tx=session.beginTransaction();
		try {
			/*
			 * Session API
			 * void remove(Object persistenEntity)
			 */
			user=session.createQuery(jpql, User.class)
					.setParameter("em",email1)
					.getSingleResult();//select
			//user - persistent entity
			session.remove(user);//user - REMOVED (simply marked for removal - not yet removed from L1 & DB
			tx.commit();//DML - delete 
			mesg="user deleted";
		} catch (RuntimeException e) {
			if(tx != null)
			{
				tx.rollback();
			}
			//re throw the exception to the caller
			throw e;
		}
		//user -transient
		return mesg;
	}//user - GC : doesn't exist
	
	@Override
//	Here we are selecting only selected fields so we are using the records UserDTO as Generics Datatype and stored using UserDTO Typed list because we are only selecting the limited fields
	public List<UserDTO> getSelectedUserDetails(UserRole role1) {
		List<UserDTO> list = null;
		// statement block
//		This is jpql where first we are creating a object of UserDTO using new com.cdac.dtos.UserDTO then 
//		(u.userId,u.fullName,u.phone,u.regAmount) is the canonical constructor of the records class UserDTO 
//		and all this fields parameter are getting from entities and we putting it into the record/ UserDTO as a object/encapsulator/holder
		String jpql =
				"""
				select
				new com.cdac.dtos.UserDTO
				(u.userId,u.fullName,u.phone,u.regAmount)
				from User u where u.role=:rl
				""";
		// 1. Get Session from SessionFactory
		Session session = HibernateUtils.getFactory().getCurrentSession();
		// 2. Begin a Tx
		Transaction tx = session.beginTransaction();
		try {
// Here createQuery(jpql, UserDTO.class). In Record class we are using UserDTO.class instead of User.class  as we want only selected data that is present in UserDTO 
//	 setParameter("rl", role1).getResultList();  ==> rl ==>Named entity and  role1==> Parameter (Actual Real Value )
			list = session.createQuery(jpql, UserDTO.class).setParameter("rl", role1).getResultList();
			tx.commit();

		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			// re throw the exception to the caller
			throw e;
		}
		return list;
	}
	/*
	 * Reduce the reg amount of all users from specific role
I/p - role discount
	 */
	@Override
	public String applyDiscountInRegAmount(UserRole role1,int discount) {
		String mesg="bulk updation failed";
		String jpql=
				"""
				update User u set u.regAmount=u.regAmount-:disc 
				where u.role=:rl
				""";
		// 1. Get Session from SessionFactory
		Session session = HibernateUtils.getFactory().getCurrentSession();
		// 2. Begin a Tx
		Transaction tx = session.beginTransaction();
		try {
			int count=session.createMutationQuery(jpql) 
					.setParameter("disc",discount)
					.setParameter("rl",role1)
					.executeUpdate();
			tx.commit();
			mesg="Updated "+count+" no of users";

		} catch (RuntimeException e) {
			if (tx != null) {
				tx.rollback();
			}
			// re throw the exception to the caller
			throw e;
		}
		return mesg;
	}


}
