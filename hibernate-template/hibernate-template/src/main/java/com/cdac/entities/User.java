package com.cdac.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

//import javax.annotation.processing.Generated;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
//import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/*
* ORM
* RDBMS
* Table -> Class (POJO)
* Columns -- > properties (non static data members)
* Rows -> POJOs (instances)
 */

//LOMBOK  ANNOTATIONS
//@NoArgsConstructor  ---> Generates Default Constructors 
@NoArgsConstructor

//@AllArgsConstructor --> Parameterized Constructor With All the Fields
@Getter // All Getters
@Setter // All Setters
@ToString(exclude = "password") // don't want to show password

//JPA Annotation Mandatory
@Entity // --> Mandatory JPA Annotations to declare entity class

//JPA Optional Mandatory
@Table(name = "users") // Declares table Name
public class User {
	// JPA Annotation Mandatory
	@Id // to add primary key constraint (here userId )

	/*
	 * THIS NOT FOR TABLE THIS IS FOR THE FIRST ATTRIBUTE ==> userId For automatic
	 * ID generation (Auto Increment In Mysql)
	 * 
	 * @GeneratedValue(AUTO) --> DEFAULT FOR GENERATEDVALUES -->@GeneratedValue Uses
	 * default ID generation strategy --> AUTO So this will create another table
	 * sequence | hibernate_sequence & gets IDs from that But if we want MYSQL Style
	 * - Auto Increment Use:-
	 * 
	 * @GeneratedValue(strategy=GenerationType.IDENTITY) THIS IS ENUM
	 */

//	 adds auto incremented constraint ---> 
	@GeneratedValue(strategy = GenerationType.IDENTITY)

// To change the column name use --> @Column(name="value")
	@Column(name = "user_id") // Adds Column name / changes from userId --> user_id
	private Long userId;

	@CreationTimestamp // hibernate annotation(comes from the hibernate rest comes from the
						// jakarta.persistence) to auto generate date | Time | datetime --> To Specify
						// when was the entity created(i.e Record inserted)
	@Column(name = "created_on")
	private LocalDate createdOn;

	@Column(name = "last_updated")
	@UpdateTimestamp // hibernate annotation(comes from the hibernate rest comes from the
						// jakarta.persistence) to auto update date | Time | datetime --> To Specify
						// when was the entity last updated (i.e Record updated)
	private LocalDateTime lastUpdated;

	@Column(name = "full_name", nullable = false, length = 100)
//	nullable = false, length =100  --> Default Value is true and make attribute NOT NULL || The Default Value Of length is 255
	private String fullName;

	@Column(length = 100, unique = true)
	// unique=true --> Email must be true so make it unique
	private String email;

	@Column(length = 300, nullable = false)
	private String password;

	@Column(nullable = false)
	private LocalDate dob;

	@Column(length = 20, unique = true, nullable=false)
	private String phone;

	@Enumerated(EnumType.STRING) // Column Type Enum| Varchar --> Instead of saving default enum numeric values 0 1 2
									// 3 it Stores the Enum type declared values in enum class for Mysql || For the
									// Some Databases It USes Varchar
	private UserRole role;

	@Column(name = "reg_amount", nullable = false)
	private Integer regAmount;

//	Created Due to Lombok Annotations -->@NoArgsConstructor  ---> Generates Default Constructors 
	public User(String fullName, String email, String password, LocalDate dob, String phone, UserRole role,
			Integer regAmount) {
		super();
		this.fullName = fullName;
		this.email = email;
		this.password = password;
		this.dob = dob;
		this.phone = phone;
		this.role = role;
		this.regAmount = regAmount;
	}

}
